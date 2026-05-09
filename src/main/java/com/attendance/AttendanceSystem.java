package com.attendance;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.ReplaceOptions;
import org.bson.Document;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.*;

public class AttendanceSystem {
    private MongoDatabase database;
    private MongoCollection<Document> personsCollection;
    private MongoCollection<Document> attendanceCollection;
    private boolean useMemoryFallback;
    private final List<Person> personsCache = new ArrayList<>();
    private final List<AttendanceRecord> recordsCache = new ArrayList<>();

    public AttendanceSystem() {
        try {
            if (DatabaseUtil.isMongoAvailable()) {
                database = DatabaseUtil.getDatabase();
                personsCollection = database.getCollection("persons");
                attendanceCollection = database.getCollection("attendance_records");
                useMemoryFallback = false;
            } else {
                System.err.println("MongoDB is unavailable, using in-memory fallback.");
                useMemoryFallback = true;
            }
        } catch (Exception e) {
            System.err.println("Failed to initialize MongoDB collections. Falling back to in-memory storage.");
            e.printStackTrace();
            useMemoryFallback = true;
        }
    }

    public void addPerson(Person person) {
        if (useMemoryFallback) {
            personsCache.removeIf(p -> p.getId().equals(person.getId()));
            personsCache.add(person);
            return;
        }

        Document doc = new Document("_id", person.getId())
                .append("name", person.getName())
                .append("type", person.getType());

        personsCollection.replaceOne(
            Filters.eq("_id", person.getId()),
            doc,
            new ReplaceOptions().upsert(true)
        );
    }

    public void markAttendance(String personId, LocalDate date, boolean present) {
        if (useMemoryFallback) {
            recordsCache.removeIf(r -> r.getPersonId().equals(personId) && r.getDate().equals(date));
            recordsCache.add(new AttendanceRecord(personId, date, present));
            return;
        }

        Document doc = new Document("_id", personId + "_" + date.toString())
                .append("person_id", personId)
                .append("date", Date.from(date.atStartOfDay().toInstant(ZoneOffset.UTC)))
                .append("present", present);

        attendanceCollection.replaceOne(
            Filters.eq("_id", personId + "_" + date.toString()),
            doc,
            new ReplaceOptions().upsert(true)
        );
    }

    public double getAttendancePercentage(String personId) {
        if (useMemoryFallback) {
            long total = recordsCache.stream().filter(r -> r.getPersonId().equals(personId)).count();
            if (total == 0) return 0.0;
            long present = recordsCache.stream().filter(r -> r.getPersonId().equals(personId) && r.isPresent()).count();
            return (double) present / total * 100;
        }

        long total = attendanceCollection.countDocuments(Filters.eq("person_id", personId));
        if (total == 0) return 0.0;

        long present = attendanceCollection.countDocuments(
            Filters.and(Filters.eq("person_id", personId), Filters.eq("present", true))
        );

        return (double) present / total * 100;
    }

    public int getAbsentDays(String personId) {
        if (useMemoryFallback) {
            return (int) recordsCache.stream().filter(r -> r.getPersonId().equals(personId) && !r.isPresent()).count();
        }

        return (int) attendanceCollection.countDocuments(
            Filters.and(Filters.eq("person_id", personId), Filters.eq("present", false))
        );
    }

    public List<Person> getPersons() {
        if (useMemoryFallback) {
            return new ArrayList<>(personsCache);
        }

        List<Person> persons = new ArrayList<>();
        for (Document doc : personsCollection.find()) {
            persons.add(new Person(
                doc.getString("name"),
                doc.getString("_id"),
                doc.getString("type")
            ));
        }
        return persons;
    }

    public List<AttendanceRecord> getRecords() {
        if (useMemoryFallback) {
            List<AttendanceRecord> sorted = new ArrayList<>(recordsCache);
            sorted.sort(Comparator.comparing(AttendanceRecord::getDate));
            return sorted;
        }

        List<AttendanceRecord> records = new ArrayList<>();
        for (Document doc : attendanceCollection.find().sort(new Document("date", 1))) {
            records.add(new AttendanceRecord(
                doc.getString("person_id"),
                LocalDate.ofInstant(((Date) doc.get("date")).toInstant(), ZoneOffset.UTC),
                doc.getBoolean("present")
            ));
        }
        return records;
    }

    public List<AttendanceRecord> getRecordsForPerson(String personId) {
        if (useMemoryFallback) {
            List<AttendanceRecord> records = new ArrayList<>();
            for (AttendanceRecord record : recordsCache) {
                if (record.getPersonId().equals(personId)) {
                    records.add(record);
                }
            }
            records.sort(Comparator.comparing(AttendanceRecord::getDate));
            return records;
        }

        List<AttendanceRecord> records = new ArrayList<>();
        for (Document doc : attendanceCollection.find(Filters.eq("person_id", personId))
                .sort(new Document("date", 1))) {
            records.add(new AttendanceRecord(
                doc.getString("person_id"),
                LocalDate.ofInstant(((Date) doc.get("date")).toInstant(), ZoneOffset.UTC),
                doc.getBoolean("present")
            ));
        }
        return records;
    }
}