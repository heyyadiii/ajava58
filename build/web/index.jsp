<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Student Management System</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(to right, #6dd5ed, #2193b0);
            margin: 0;
            padding: 0;
            color: white;
        }
        .navbar {
            background-color: rgba(0,0,0,0.6);
            padding: 15px;
            text-align: center;
        }
        .navbar a {
            color: white;
            text-decoration: none;
            margin: 0 15px;
            font-size: 18px;
            font-weight: bold;
        }
        .navbar a:hover {
            color: yellow;
        }
        .container {
            text-align: center;
            margin-top: 120px;
        }
        h1 {
            font-size: 40px;
            margin-bottom: 20px;
        }
        .btn {
            display: inline-block;
            padding: 12px 25px;
            margin: 15px;
            background-color: #ff9800;
            color: white;
            border-radius: 6px;
            text-decoration: none;
            font-size: 18px;
            transition: 0.3s;
        }
        .btn:hover {
            background-color: #e65100;
        }
    </style>
</head>
<body>
    <div class="navbar">
        <a href="registration.html">Register</a>
        <a href="login.html">Login</a>
        
    </div>

    <div class="container">
        <h1>Welcome to Student Management System</h1>
        <p>Manage student records easily with Register, Login and Marks Operations.</p>
        <a class="btn" href="registration.html">Get Started → Register</a>
    </div>
</body>
</html>
