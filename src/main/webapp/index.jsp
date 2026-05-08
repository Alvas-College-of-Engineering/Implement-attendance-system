<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Attendance Management System</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px;
        }

        .container {
            max-width: 1200px;
            margin: 0 auto;
            background: white;
            border-radius: 15px;
            box-shadow: 0 20px 40px rgba(0,0,0,0.1);
            overflow: hidden;
        }

        .header {
            background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
            color: white;
            padding: 30px;
            text-align: center;
        }

        .header h1 {
            font-size: 2.5em;
            margin-bottom: 10px;
            text-shadow: 2px 2px 4px rgba(0,0,0,0.3);
        }

        .header p {
            font-size: 1.2em;
            opacity: 0.9;
        }

        .content {
            padding: 40px;
        }

        .forms-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
            gap: 30px;
            margin-bottom: 40px;
        }

        .form-card {
            background: #f8f9fa;
            border-radius: 10px;
            padding: 25px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.08);
            border: 1px solid #e9ecef;
            transition: transform 0.3s ease, box-shadow 0.3s ease;
        }

        .form-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 25px rgba(0,0,0,0.15);
        }

        .form-card h2 {
            color: #495057;
            margin-bottom: 20px;
            font-size: 1.4em;
            border-bottom: 2px solid #007bff;
            padding-bottom: 10px;
        }

        .form-group {
            margin-bottom: 15px;
        }

        label {
            display: block;
            margin-bottom: 5px;
            font-weight: 600;
            color: #495057;
        }

        input[type="text"],
        input[type="date"],
        select {
            width: 100%;
            padding: 12px;
            border: 2px solid #ced4da;
            border-radius: 6px;
            font-size: 16px;
            transition: border-color 0.3s ease, box-shadow 0.3s ease;
        }

        input[type="text"]:focus,
        input[type="date"]:focus,
        select:focus {
            outline: none;
            border-color: #007bff;
            box-shadow: 0 0 0 3px rgba(0,123,255,0.25);
        }

        .checkbox-group {
            display: flex;
            gap: 20px;
            margin: 15px 0;
            justify-content: center;
        }

        .checkbox-option {
            display: flex;
            align-items: center;
            gap: 8px;
        }

        .checkbox-group input[type="radio"] {
            width: auto;
            margin: 0;
            transform: scale(1.2);
        }

        .checkbox-group label {
            margin-bottom: 0;
            font-weight: 500;
            cursor: pointer;
        }

        .btn {
            background: linear-gradient(135deg, #007bff 0%, #0056b3 100%);
            color: white;
            padding: 12px 30px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 16px;
            font-weight: 600;
            transition: transform 0.2s ease, box-shadow 0.2s ease;
            width: 100%;
        }

        .btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(0,123,255,0.4);
        }

        .btn:active {
            transform: translateY(0);
        }

        .result-section {
            background: #f8f9fa;
            border-radius: 10px;
            padding: 25px;
            margin-top: 30px;
            border-left: 4px solid #28a745;
        }

        .result-section h3 {
            color: #495057;
            margin-bottom: 15px;
            font-size: 1.3em;
        }

        .result-content {
            background: white;
            padding: 20px;
            border-radius: 6px;
            border: 1px solid #dee2e6;
            white-space: pre-line;
            line-height: 1.6;
        }

        .success-message {
            color: #28a745;
            font-weight: 600;
        }

        .error-message {
            color: #dc3545;
            font-weight: 600;
        }

        @media (max-width: 768px) {
            .content {
                padding: 20px;
            }

            .forms-grid {
                grid-template-columns: 1fr;
                gap: 20px;
            }

            .header h1 {
                font-size: 2em;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>📊 Attendance Management System</h1>
            <p>Manage employee and student attendance efficiently</p>
        </div>

        <div class="content">
            <div class="forms-grid">
                <div class="form-card">
                    <h2>👤 Add Person</h2>
                    <form action="attendance" method="post">
                        <div class="form-group">
                            <label for="name">Full Name:</label>
                            <input type="text" id="name" name="name" required placeholder="Enter full name">
                        </div>

                        <div class="form-group">
                            <label for="id">ID:</label>
                            <input type="text" id="id" name="id" required placeholder="Enter unique ID">
                        </div>

                        <div class="form-group">
                            <label for="type">Type:</label>
                            <select id="type" name="type" required>
                                <option value="">Select type</option>
                                <option value="employee">👔 Employee</option>
                                <option value="student">🎓 Student</option>
                            </select>
                        </div>

                        <input type="submit" name="action" value="Add Person" class="btn">
                    </form>
                </div>

                <div class="form-card">
                    <h2>📅 Mark Attendance</h2>
                    <form action="attendance" method="post">
                        <div class="form-group">
                            <label for="personId">Person ID:</label>
                            <input type="text" id="personId" name="personId" required placeholder="Enter person ID">
                        </div>

                        <div class="form-group">
                            <label for="date">Date:</label>
                            <input type="date" id="date" name="date" required value="<%= java.time.LocalDate.now() %>">
                        </div>

                        <div class="checkbox-group">
                            <div class="checkbox-option">
                                <input type="radio" id="present" name="attendance" value="present" checked>
                                <label for="present">✅ Present</label>
                            </div>
                            <div class="checkbox-option">
                                <input type="radio" id="absent" name="attendance" value="absent">
                                <label for="absent">❌ Absent</label>
                            </div>
                        </div>

                        <input type="submit" name="action" value="Mark Attendance" class="btn">
                    </form>
                </div>

                <div class="form-card">
                    <h2>📊 View Report</h2>
                    <form action="attendance" method="get">
                        <div class="form-group">
                            <label for="reportId">Person ID:</label>
                            <input type="text" id="reportId" name="personId" required placeholder="Enter person ID">
                        </div>

                        <input type="submit" value="View Report" class="btn">
                    </form>
                </div>
            </div>

            <% if (request.getAttribute("result") != null) { %>
            <div class="result-section">
                <h3>📋 Result</h3>
                <div class="result-content <%= request.getAttribute("result").toString().contains("not found") || request.getAttribute("result").toString().contains("Error") ? "error-message" : "success-message" %>">
                    <%= request.getAttribute("result") %>
                </div>
            </div>
            <% } %>
        </div>
    </div>

    <script>
        // Auto-fill today's date for attendance marking
        document.addEventListener('DOMContentLoaded', function() {
            const today = new Date().toISOString().split('T')[0];
            document.getElementById('date').value = today;
        });

        // Add some interactivity
        const forms = document.querySelectorAll('form');
        forms.forEach(form => {
            form.addEventListener('submit', function(e) {
                const submitBtn = this.querySelector('.btn');
                submitBtn.textContent = 'Processing...';
                submitBtn.disabled = true;

                // Re-enable after a short delay (in case of client-side validation failure)
                setTimeout(() => {
                    submitBtn.disabled = false;
                    submitBtn.textContent = submitBtn.value || 'Submit';
                }, 2000);
            });
        });
    </script>
</body>
</html>