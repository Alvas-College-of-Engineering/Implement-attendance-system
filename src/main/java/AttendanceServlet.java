package com.attendance;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AttendanceServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private AttendanceSystem system;

    @Override
    public void init() throws ServletException {
        super.init();
        system = new AttendanceSystem();
    }

    @Override
    public void destroy() {
        DatabaseUtil.closeConnection();
        super.destroy();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String result = "";

        if ("Add Person".equals(action)) {
            String name = request.getParameter("name");
            String id = request.getParameter("id");
            String type = request.getParameter("type");
            Person person = new Person(name, id, type);
            system.addPerson(person);
            result = "✅ Person added successfully: " + name + " (ID: " + id + ")";
        } else if ("Mark Attendance".equals(action)) {
            String personId = request.getParameter("personId");
            String dateStr = request.getParameter("date");

            // Check if person exists
            Person person = system.getPersons().stream()
                .filter(p -> p.getId().equals(personId))
                .findFirst().orElse(null);

            if (person == null) {
                result = "❌ Error: Person with ID " + personId + " not found. Please add the person first.";
            } else {
                LocalDate date = LocalDate.parse(dateStr);
                String attendanceStatus = request.getParameter("attendance");
                boolean present = "present".equals(attendanceStatus);
                system.markAttendance(personId, date, present);
                result = "✅ Attendance marked successfully for " + person.getName() + " (" + personId + ") on " + date + ": " + (present ? "Present" : "Absent");
            }
        }

        request.setAttribute("result", result);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String personId = request.getParameter("personId");
        StringBuilder report = new StringBuilder();

        Person person = system.getPersons().stream()
            .filter(p -> p.getId().equals(personId))
            .findFirst().orElse(null);

        if (person == null) {
            report.append("❌ Person not found.");
        } else {
            long totalDays = system.getRecordsForPerson(personId).size();
            long presentDays = system.getRecordsForPerson(personId).stream().filter(r -> r.isPresent()).count();
            long absentDays = totalDays - presentDays;
            double percentage = totalDays > 0 ? (double) presentDays / totalDays * 100 : 0.0;

            report.append("📊 <strong>Attendance Report for ").append(person.getName()).append(" (").append(person.getType()).append(")</strong><br><br>");

            report.append("📈 <strong>Overall Statistics:</strong><br>");
            report.append("• Total Days Recorded: ").append(totalDays).append("<br>");
            report.append("• Present Days: ").append(presentDays).append("<br>");
            report.append("• Absent Days: ").append(absentDays).append("<br>");
            report.append("• Attendance Percentage: ").append(String.format("%.1f", percentage)).append("%<br><br>");

            if (totalDays > 0) {
                report.append("📅 <strong>Detailed Attendance Records:</strong><br>");
                system.getRecordsForPerson(personId).stream()
                    .forEach(r -> report.append("• ").append(r.getDate()).append(": ").append(r.isPresent() ? "✅ Present" : "❌ Absent").append("<br>"));
            } else {
                report.append("📝 No attendance records found for this person.<br>");
            }
        }

        request.setAttribute("result", report.toString());
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}