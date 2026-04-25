<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="ZZZ.SessionInfo" %>
<%
//Servletのデータ受け取り
request.setCharacterEncoding("UTF8");
SessionInfo si = (SessionInfo) session.getAttribute("si");


%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8"/>
<title>セッション情報表示</title>
</head>
<body>
<h1>ユーザ名</h1>
<p><%=si.getSessionusername()%></p>
<h1>セッション生成時間</h1>
<p><%=si.getSessiontime()%></p>
<h1>現在時間</h1>
<p>現在時刻は<span id="real-time"></span>です</p>

<form action=/SessionLogin/Judge method="post">

<input type="submit">
</form> 
 
 
 
<script type="text/javascript">
function Time() {
   var realTime = new Date();
   var hour = realTime.getHours();
   var minutes  = realTime.getMinutes();
   var seconds  = realTime.getSeconds();
   var text = hour + ":" + minutes + ":" + seconds;
   document.getElementById("real-time").innerHTML = text;
}
setInterval('Time()',1000);
  </script>
</body>
</html>
