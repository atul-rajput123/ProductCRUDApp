<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <style>
        body {
            background-color: aqua;
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
        }

        .contain {
            margin: 50px auto;
            width: 80%;
            max-width: 1200px;
            padding: 20px;
            border: 2px solid rgb(66, 66, 144);
            border-radius: 20px;
            background-color: rgb(81, 59, 29);
            text-align: center;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
            border-radius: 10px;
            overflow: hidden;
        }

        th, td {
            padding: 12px;
            border: 1px solid #ccc;
            text-align: center;
        }

        th {
            background: rgb(66, 66, 144);
            color: white;
        }

        a {
            text-decoration: none;
            color: black;
            font-size: 16px;
            padding: 6px 12px;
            margin: 3px;
            border-radius: 6px;
            display: inline-block;
            transition: 0.3s;
        }

        a:hover {
            opacity: 0.8;
        }

        .btn-update {
            background-color: yellow;
            color: black;
        }

        .btn-delete {
            background-color: red;
            color: white;
        }

        .btn-add {
            background-color: lightblue;
            margin-top: 20px;
            display: inline-block;
        }
    </style>
</head>
<body>
    <div class="contain">

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Product Name</th>
                    <th>Description</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="u" items="${productslist}">
                    <tr>
                        <td>${u.id}</td>
                        <td>${u.productName}</td>
                        <td>${u.productDes}</td>
                        <td>
                            <a class="btn-update" href="${pageContext.request.contextPath}/update/${u.id}">Update</a>
                            <a class="btn-delete" href="${pageContext.request.contextPath}/delete/${u.id}">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <a class="btn-add" href="${pageContext.request.contextPath}/insert">Add Product</a>

    </div>
</body>
</html>
