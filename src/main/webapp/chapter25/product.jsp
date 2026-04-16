<%@page contentType="text/html; charset=UTF-8" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@include file="../header.html" %>
<%@include file="menu.jsp" %>

<p>検索条件を入力してください。</p>
<form action="Product.action" method="post" style="margin-bottom: 20px;">
    商品名: <input type="text" name="keyword"><br>
    
    <%-- 範囲指定用の入力欄 --%>
    価格: <input type="number" name="minPrice" min="0" placeholder="0"> 円 〜 
          <input type="number" name="maxPrice" min="0" placeholder="9999"> 円
    <br>
    
    <input type="submit" value="検索">
</form>
<hr>

<table style="border-collapse:separate;border-spacing:10px;">
<c:forEach var="product" items="${list}">
	<tr>
	<td>商品${product.id}</td>
	<td><img src="image/${product.id}.jpg" height="64"></td>
	<td>${product.name}</td>
	<td>${product.price}円</td>
	<td><a href="CartAdd.action?id=${product.id}">カートに追加</a></td>
	<%-- product.jsp の各商品ループ内 --%>
	<%-- product.jsp のループ内 --%>
	<td>
	    <c:set var="isFav" value="false" />
	    <c:forEach var="f" items="${favorite}">
	        <c:if test="${f.id == product.id}"><c:set var="isFav" value="true" /></c:if>
	    </c:forEach>
	
	    <a href="FavoriteUpdate.action?id=${product.id}" style="text-decoration:none;">
	        <c:choose>
	            <c:when test="${isFav}">
	                <span style="color:red;">❤️</span>
	            </c:when>
	            <c:otherwise>
	                <span style="color:gray;">♡</span>
	            </c:otherwise>
	        </c:choose>
	    </a>
	</td>
	</tr>
</c:forEach>
</table>

<%@include file="../footer.html" %>
