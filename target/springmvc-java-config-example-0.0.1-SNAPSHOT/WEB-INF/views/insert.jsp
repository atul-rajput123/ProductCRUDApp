<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
    <link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/insert.css' />">
    </head>

    <body>
    <form action="insert" method="post">
    <div class="data">
        <input type="text" name="productName" placeholder="Product Name"/><br><br>
        <input type="textarea" name="productDes" placeholder="Descrivtion..."/><br><br>
        <input type="submit"/>
       
        <a href="${pageContext.request.contextPath}/home">Back</a>
    </div>
    </form>
    </body>

</html>