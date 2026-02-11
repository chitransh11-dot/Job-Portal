<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.dao.JobDao" %>
<%@ page import="com.entity.Job" %>
<%@ page import="com.db.DB_Connect" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html>
<head>
<%@ include file="All_Component/AllCss.jsp" %>
<meta charset="UTF-8">
<title>All Jobs</title>

</head>
<body style="background-color:#f0f1f0;">
<c:if test="${userobj.role ne 'admin'}">
<c:redirect url="login.jsp"></c:redirect>
</c:if>
<%@ include file="All_Component/AllNavbar.jsp" %>

<div class="container">
  <div class="row">
    <div class="col-md-12">
      <h5 class="text-center text-primary">All Jobs</h5>
       <c:if test="${not empty succMsg}">
          <div class="alert alert-success" role="alert">${succMsg }</div>
          <c:remove var="succMsg"/>
          </c:if>
<%
   JobDao dao = new JobDao(DB_Connect.getConn());
   List<Job> list = dao.getAllJobs();
   for(Job j : list) {
%>
      <div class="card mt-2">
        <div class="card-body">
          <div class="text-center text-primary">
            <i class="far fa-clipboard fa-2x"></i>
          </div>

         
          <h6><%= j.getTitle() %></h6>
          <p><%= j.getDescription() %></p>
          <br>

        
          <div class="form-row">
            <div class="form-group col-md-3">
              <input type="text" class="form-control form-control-sm" 
                     value="Location: <%= j.getLocation() %>" readonly>
            </div>
            <div class="form-group col-md-3">
              <input type="text" class="form-control form-control-sm" 
                     value="Category: <%= j.getCategory() %>" readonly>
            </div>
            <div class="form-group col-md-3">
              <input type="text" class="form-control form-control-sm" 
                     value="Status: <%= j.getStatus() %>" readonly>
            </div>
          </div>

          
          <h6>Publish Date: <%= j.getPdate() %></h6>

       
          <div class="text-center">
            <a href="edit.jsp?id=<%= j.getId() %>" class="btn btn-sm bg-success text-white">Edit</a>
            <a href="delete?id=<%=j.getId()%>" class="btn btn-sm bg-danger text-white">Delete</a>
          </div>
        </div>
      </div> 
<% } %>
    </div>
  </div>
</div>

</body>
</html>