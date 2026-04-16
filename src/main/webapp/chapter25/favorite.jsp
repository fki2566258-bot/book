<%@page contentType="text/html; charset=UTF-8" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@include file="../header.html" %>
<%@include file="menu.jsp" %>

<p>お気に入り</p>
<hr>

<c:choose>
    <c:when test="${not empty favorite}">
        <table style="border-collapse:separate;border-spacing:10px;">
        <c:forEach var="p" items="${favorite}">
            <tr>
                <td>商品${p.id}</td>
                <td><img src="image/${p.id}.jpg" height="64"></td>
                <td>${p.name}</td>
                <td>${p.price}円</td>
                <td><a href="CartAdd.action?id=${p.id}">カートに追加</a></td>
                <td><a href="FavoriteUpdate.action?id=${p.id}&from=favorite">❤️ 削除</a></td>
            </tr>
        </c:forEach>
        </table>
    </c:when>
    <c:otherwise>
        <p>お気に入り登録されている商品はありません。</p>
    </c:otherwise>
</c:choose>

<%@include file="../footer.html" %>