<%@ page import="java.sql.Connection" %>
<%@ page import="com.db.DB_Connect" %>


<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>

<%@include file="All_Component/AllCss.jsp"%>
<style type="text/css">
.back-img{
 background:url("img/img1.png");
 width:100%;
 height:84vh;
 background-repeat: no-repeat;
 background-size: cover;
  }
</style>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<!-- Updated -->
<%@include file="All_Component/AllNavbar.jsp"%>

<div class="container-fluid back-img">
<div class="text-center">
<h1 class="text-white p-4">
<i class="fa fa-book" aria-hidden="true"></i>Online Job Portal</h1></div>
</div>
<%@include file="All_Component/footer.jsp"%>
</body>
</html>