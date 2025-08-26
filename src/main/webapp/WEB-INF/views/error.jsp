<%@ page isErrorPage="true" contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Error Page</title>
    <style>
        body {
            background-color: #f2f2f2;
            font-family: Arial, sans-serif;
            text-align: center;
            padding: 50px;
        }
        .error-box {
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0px 0px 10px gray;
            display: inline-block;
            max-width: 600px;
        }
        h2 {
            color: red;
        }
        .btn {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 20px;
            background: #007BFF;
            color: white;
            text-decoration: none;
            border-radius: 8px;
        }
        .btn:hover {
            background: #0056b3;
        }
        .details {
            margin-top: 15px;
            font-size: 14px;
            color: gray;
            word-break: break-word;
        }
    </style>
</head>
<body>
    <div class="error-box">
        <h2> Oops! Something went wrong</h2>
        <p>An unexpected error occurred. Please try again later.</p>

        
        <div class="details">
            <b>Error:</b> ${exception.message}
        </div>

        
        <a href="javascript:history.back()" class="btn">Go Back</a>

       
        <a href="${pageContext.request.contextPath}/login" class="btn">Go Login</a>
    </div>
</body>
</html>
