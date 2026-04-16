<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>
<%-- pageディレクティブのimport属性で
別のクラスをインポートできる--%>

<%@page import="java.util.Date" %>

<p>Hello!</p>
<p>こんにちは！</p>

<p><%=new Date() %></p>

<%@include file="../footer.html" %>
