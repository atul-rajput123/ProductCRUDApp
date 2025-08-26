<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
    <head>
       <link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/registration.css' />">
    <script src="<c:url value='/resources/js/registration.js' />"></script>
    </head>                                                       

    <body>
    <form action="registration" method="post" enctype="multipart/form-data"  modelAttribute="user">
        <div class="forms">
        <div class="head">
            <h1>Registration</h1>
        </div>
        <div class="container">
            <label for="uname" >User Name</label><br>
            <input type="text" placeholder="Enter Name" name="uName" required><br><br>

            <label for="uname" >User Email</label><br>
            <input type="email" placeholder="Enter Email" name="email" required><br><br>

            <label for="uname" >User Contect</label><br>
            <input type="text" placeholder="Enter Contect" name="contact" required><br><br>

            <label for="uname" >User Password</label><br>
            <input type="password" placeholder="Enter Password" name="password" required><br><br>
        
             <label for="file-upload" class="custom-file-upload">
              Upload Profile Photo
         </label>
         <input id="file-upload" type="file" name="photo"/><br><br>
         <button id="submit" type="submit">Register</button>
          <a href="${pageContext.request.contextPath}/login">Login</a>
        </div>
        
        
        </div>
        </form>
    </body>
</html>