<jsp:useBean id="employee" scope="request" type="com.lugovoy.spring.mvc.Employee"/>
<!DOCTYPE html>
<html>

<body>

<h2>Dear Employee name</h2>
<br>
<br>
<%-- Your name: ${param.employeeName}--%>
Your name: ${employee.name}
<br>
Your surname: ${employee.surname}
<br>
Your salary: ${employee.salary}
<br>
Your Department: ${employee.department}
<br>
Your Car: ${employee.carBrend}
<br>
Your Langvich: ${employee.languvich}
<br>
Your Emailo: ${employee.email}
</form>
</body>


</html>
