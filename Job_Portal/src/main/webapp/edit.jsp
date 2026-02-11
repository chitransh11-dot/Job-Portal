  <%@ page import="com.dao.JobDao" %>
<%@ page import="com.db.DB_Connect" %>
<%@ page import="com.entity.Job" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
  
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Job</title>
<%@ include file="All_Component/AllCss.jsp" %>
</head>
<body style="background-color:#f0f1f0;">
<c:if test="${userobj.role ne 'admin'}">
<c:redirect url="login.jsp"></c:redirect>
</c:if>
<%@ include file="All_Component/AllNavbar.jsp" %>

<div class="container p-2">
  <div class="col-md-10 offset-md-1">
    <div class="card">
      <div class="card-body">
        <div class="text-center text-success">
          <i class="fas fa-user-friends fa-3x"></i>
        <%
        int id = Integer.parseInt(request.getParameter("id"));
        JobDao dao = new JobDao(DB_Connect.getConn());
        Job j = dao.getJobById(id);
        %>
          <h5>Edit Jobs</h5>
        </div>

        <!-- FORM START -->
        <form action="update" method="post">
        <input type="hidden" value="<%=j.getId()%>" name="id">
          <!-- Title -->
          <div class="form-group">
            <label>Enter Title</label>
            <input type="text" name="title" required class="form-control" value ="<%=j.getTitle()%>">
          </div>

          <!-- Row with Location, Category, Status -->
          <div class="form-row">
            <!-- Location -->
            <div class="form-group col-md-4">
              <label>Location</label>
              <select name="location" class="custom-select" id ="inlineFormCustomSelectPref">
                <option value="<%=j.getLocation()%>"><%=j.getLocation()%></option>
                <option value="Lucknow">Lucknow</option>
                <option value="Delhi">Delhi</option>
                <option value="Noida">Noida</option>
                <option value="Mumbai">Mumbai</option>
                <option value="Gurugram">Gurugram</option>
              </select>
            </div>

          
            <div class="form-group col-md-4">
              <label>Category</label>
              <select name="category" class="custom-select">
                <option value="<%=j.getCategory()%>"><%=j.getCategory()%></option>
                <option value="IT">IT</option>
                <option value="Developer">Developer</option>
                <option value="Banking">Banking</option>
                <option value="BPO">BPO</option>
                <option value="Finance">Finance</option>
              </select>
            </div>

         
            <div class="form-group col-md-4">
              <label>Status</label>
              <select class="form-control" name="status">
                <option class="Active" value=<%=j.getStatus()%>><%=j.getStatus()%></option>
                <option class="Active"  value="active"></option>
                <option class="Inactive" value="inactive">Inactive</option>
              </select>
            </div>
          </div>

          <!-- Description -->
          <div class="form-group">
            <label>Description</label>
            <textarea required rows="6" name="desc" class="form-control" ><%=j.getDescription()%></textarea>
          </div>

          <!-- Publish Button -->
          <button type="submit" class="btn btn-success">Update Job</button>
        </form>
        <!-- FORM END -->

      </div>
    </div>
  </div>
</div>
</body>
</html>