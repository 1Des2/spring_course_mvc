<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--@elvariable id="employee" type="com.lugovoy.spring.mvc.Employee"--%>
<!DOCTYPE html>
<html>

<body>

<h2>Dear Employee</h2>
<br>
<br>

<form:form action = "showDetails" modelAttribute="employee">

    Name<form:input path="name"/>
    <form:errors path="name"/>
    <br><br>
    Surname<form:input path="surname"/>
    <br><br>
    Salary<form:input path="salary"/>
    <br><br>
    Department <form:select path="department">
     <form:option value="Information Technology" label="IT"/>
     <form:option value="Human Resources" label="HR"/>
     <form:option value="Sales" label="Sales"/>
    </form:select>
    <br>
    Your car?
    <br>
    BMW<form:radiobutton path="carBrend" value="BMW"/>
    Audi<form:radiobutton path="carBrend" value="Audi"/>
    Mers<form:radiobutton path="carBrend" value="Mers"/>
    <br><br>
    Your languvich(s)
    <br>
    EN<form:checkbox path="languvich" value="Ingilsh"/>
    FR<form:checkbox path="languvich" value="Franse"/>
    RU<form:checkbox path="languvich" value="Rusland"/>
    <br><br>
    You Email
    <br>
    Email<form:input path="email"/>
    <form:errors path="email"/>
    <br><br>
    <input type="submit" value="ok">


</form:form>

</body>


</html>
