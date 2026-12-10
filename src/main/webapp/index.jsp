<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>JSP - Hello World</title>
</head>
<body>
<form action="calculate" method="get">
 enter a number: <input type="text" name="num1">
 <br>
 enter a number: <input type="text" name="num2">
<br>
enter operation:<select  name="operations"  >
    <option value="+">add</option>
    <option value="-">sub</option>
    <option value="*">mult</option>
    <option value="/">devision</option>
  </select>
 <input type="submit">
</form>
<br/>
<a href="hello-servlet">Hello Servlet</a>
</body>
</html>