<%@ page import="java.util.*" %>
<%@ page import="com.tp.*" %>

<%
CustomerDAO dao = new CustomerDAO();
List<Customer> clientes = dao.list();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Clientes</title>
</head>
<body>

<h2>Cadastro de Clientes</h2>

<form action="customer" method="post">

<input type="hidden"
       name="action"
       value="insert" required>

Nome:
<input type="text"
       name="name" required>

<br><br>

Cidade:
<input type="text"
       name="city" required>

<br><br>

Grade:
<input type="number"
       name="grade" required>

<br><br>

Salesman ID:
<input type="number"
       name="salesmanId" required>

<br><br>

<button type="submit">
Cadastrar
</button>

</form>

<hr>

<h2>Clientes Cadastrados</h2>

<table border="1">

<tr>
<th>ID</th>
<th>Nome</th>
<th>Cidade</th>
<th>Grade</th>
<th>Vendedor</th>
<th>Ação</th>
</tr>

<%
for(Customer c : clientes){
%>

<tr>

<td><%=c.getId()%></td>
<td><%=c.getName()%></td>
<td><%=c.getCity()%></td>
<td><%=c.getGrade()%></td>
<td><%=c.getSalesmanId()%></td>

<td>

<form action="customer"
      method="post">

<input type="hidden"
       name="action"
       value="delete">

<input type="hidden"
       name="id"
       value="<%=c.getId()%>">

<button type="submit">
Excluir
</button>

</form>

</td>

</tr>

<%
}
%>

</table>

<br>

<a href="index.jsp">Voltar</a>

</body>
</html>