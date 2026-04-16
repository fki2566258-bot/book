<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>

<jsp:useBean id="product" class="bean.Product" scope="request" /> // 1

<p>
<jsp:getProperty name="product" property="id" />： // 2
<jsp:getProperty name="product" property="name" />：
<jsp:getProperty name="product" property="price" />
</p>

<%@include file="../footer.html" %>