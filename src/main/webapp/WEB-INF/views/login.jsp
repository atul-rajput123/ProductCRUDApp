<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html>
  <head>
   <link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/registration.css' />">
  </head>

       <body>
        <form action="home" method="post">
        <div class="forms">

        <div class="head">
            <h1>Login</h1>
        </div>
        <div class="container">
            
            <label for="uname" >User Email</label><br>
            <input type="email" placeholder="Enter Email" name="email" required><br><br>

            <label for="uname" >User Password</label><br>
            <input type="password" placeholder="Enter Password" name="password" required><br><br>
        
             
         
         <button  id="submit" type="submit">Login</button>
          <a  href="${pageContext.request.contextPath}/registration">Registration</a>
        </div>
        
        
        </div>
        </form>
    </body>
   
   
</html>