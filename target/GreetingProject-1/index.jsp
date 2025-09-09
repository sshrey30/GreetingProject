<%@page import="org.example.SavingsAccount"%>
<%
SavingsAccount acc = new SavingsAccount(1000);
%>

<h2>Available Balance = <%=acc.showBalance() %></h2>

<%
acc.withdraw(250);
%>

<h2>Available Balance = <%=acc.showBalance() %></h2>
