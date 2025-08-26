<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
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
            max-width: 700px;
            padding: 20px;
            border: 2px solid rgb(66, 66, 144);
            border-radius: 20px;
            background-color: rgb(81, 59, 29);
            text-align: center;
        }

        .cards {
            display: flex;
            flex-direction: column;   
            align-items: flex-start;
            margin-bottom: 20px;
            background: rgb(29, 45, 59);
            padding: 10px;
            border-radius: 10px;
            color: white; 
        }

        input[type="text"]
        {
            width: 400px;
            height: 50px;
            font-size: large;
        }

        a {
            text-decoration: none;
            color: black;
            background-color: blanchedalmond;
            font-size: 18px;
            padding: 8px 15px;
            margin: 5px;
            border-radius: 10px;
            display: inline-block;
            transition: 0.3s;
            
        }

        a:hover {
            background-color: lightgreen;
        }

        .btn-add {
            background-color: lightblue;
            margin-top: 15px;
        }
    </style>
</head>
<body>
       <form action="${pageContext.request.contextPath}/update" method="post">
    <div class="contain">

        <div class="cards">
            <label>ID: ${productdto.id}</label><br><br>
            <input type="text" value="${productdto.productName}" name="productName"><br><br>
            <textarea name="productDes">${productdto.productDes}</textarea><br><br>
        </div>

            <input type="hidden" name="id" value="${productdto.id}">
            <input type="submit" class="btn-add" value="Update Product">
        </form>

    </div>
</body>
</html>
