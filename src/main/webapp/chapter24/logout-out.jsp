<%@page contentType="text/html; charset=UTF-8" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@include file="../header.html" %>
<%@include file="menu.jsp" %>

<h2>ご購入ありがとうございました！</h2>

<div style="border: 1px solid #ccc; padding: 15px; margin-bottom: 20px;">
    <h3>■ お届け先情報</h3>
    <p>お名前：<strong>${name} 様</strong></p>
    <p>ご住所：${address}</p>
</div>

<h3>■ 購入商品明細</h3>
<table border="1" style="border-collapse: collapse; width: 100%;">
    <tr style="background: #eee;">
        <th>商品名</th>
        <th>価格</th>
        <th>数量</th>
    </tr>
    <c:forEach var="item" items="${purchasedItems}">
        <tr>
            <td>${item.product.name}</td>
            <td>${item.product.price}円</td>
            <td>${item.count}個</td>
        </tr>
    </c:forEach>
</table>

<%@include file="../footer.html" %>