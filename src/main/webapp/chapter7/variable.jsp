<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>

<%--宣言による変数の定義
　ほぼグローバル変数 --%>
<%! int countA=0; %>

<%--宣言ではない変数の定義 
　ほぼローカル変数--%>

<%
	int countB=0;
	countA++;
	countB++;
%>

<p>宣言による変数countAは<%=countA%></p>
<p>スクリプトレット内の変数countBは<%=countB%></p>

<%@include file="../footer.html" %>
