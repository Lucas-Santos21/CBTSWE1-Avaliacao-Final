<%@ page import="java.util.*" %>
<%@ page import="com.tp.*" %>

<%
SalesmanDAO dao = new SalesmanDAO();
List<Salesman> vendedores = dao.list();
%>

<h2>Cadastro de Vendedores</h2>

<form action="salesman" method="post">

Nome:
<input type="text" name="name" required>

<br><br>

Cidade:
<input type="text" name="city" required>

<br><br>

Comissão:
<input type="text" name="commission" required>

<br><br>

<button type="submit">
Cadastrar
</button>

</form>

<hr>

<table border="1">

<tr>
<th>ID</th>
<th>Nome</th>
<th>Cidade</th>
<th>Comissão</th>
<th>Ações</th>
</tr>

<%
for(Salesman s : vendedores){
%>

<tr>

<td><%=s.getId()%></td>
<td><%=s.getName()%></td>
<td><%=s.getCity()%></td>
<td><%=s.getCommission()%></td>

<td>

<form action="salesman" method="post">

<input type="hidden"
       name="action"
       value="delete">

<input type="hidden"
       name="id"
       value="<%=s.getId()%>">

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