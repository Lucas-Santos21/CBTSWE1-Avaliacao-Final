<%@ page import="java.util.*" %>
<%@ page import="com.tp.*" %>

<%
OrdersDAO dao = new OrdersDAO();
List<Orders> pedidos = dao.list();
%>

<h2>Cadastro de Pedidos</h2>

<form action="orders" method="post">

Valor:
<input type="text" name="purchAmt" required>

<br><br>

Data:
<input type="date" name="date" required>

<br><br>

ID do Cliente:
<input type="number" name="customerId" required>

<br><br>

ID do Vendedor:
<input type="number" name="salesmanId" required>

<br><br>

<button type="submit">
Cadastrar
</button>

</form>

<hr>

<table border="1">

<tr>
<th>ID</th>
<th>Valor</th>
<th>Data</th>
<th>Cliente</th>
<th>Vendedor</th>
<th>Ações</th>
</tr>

<%
for(Orders o : pedidos){
%>

<tr>

<td><%=o.getId()%></td>
<td><%=o.getPurchAmt()%></td>
<td><%=o.getDate()%></td>
<td><%=o.getCustomerId()%></td>
<td><%=o.getSalesmanId()%></td>

<td>

<form action="orders"
      method="post">

<input type="hidden"
       name="action"
       value="delete">

<input type="hidden"
       name="id"
       value="<%=o.getId()%>">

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

<a href="index.jsp">
Voltar
</a>