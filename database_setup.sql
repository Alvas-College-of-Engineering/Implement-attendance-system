# MongoDB Setup for Attendance System
# This file contains setup instructions for MongoDB instead of SQL

# 1. Install MongoDB (if not already installed)
# For macOS with Homebrew:
# brew install mongodb-community
# brew services start mongodb-community

# 2. The application will automatically create the database and collections
# Database name: attendance_db
# Collections: persons, attendance_records

# 3. No manual schema creation is needed - MongoDB is schemaless

# 4. To verify MongoDB is running:
# mongosh
# use attendance_db
# show collections

# The application will handle all database operations automatically.
    UNIQUE KEY unique_person_date (person_id, date)
);

-- Sample data (optional)
INSERT INTO persons (id, name, type) VALUES
('EMP001', 'John Doe', 'employee'),
('STU001', 'Jane Smith', 'student')
ON DUPLICATE KEY UPDATE name=VALUES(name), type=VALUES(type);

INSERT INTO attendance_records (person_id, date, present) VALUES
('EMP001', CURDATE(), true),
('STU001', CURDATE(), true)
ON DUPLICATE KEY UPDATE present=VALUES(present);