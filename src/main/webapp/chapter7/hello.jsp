<%-- pageディレクティブで文字エンコーディングを指定 --%>
<%@page contentType="text/html; charset=UTF-8" %>

<p>Hello!</p>
<p>こんにちは！</p>
<%-- html のなかにJavaのプログラムを埋め込む --%>
<p>天皇陛下万歳！！</p>
<p><% out.println(new java.util.Date()); %></p>