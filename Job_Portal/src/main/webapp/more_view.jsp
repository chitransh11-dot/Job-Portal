<%@page import="java.util.List"%>
<%@page import="java.util.ArrayList"%>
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
<meta charset="ISO-8859-1">
<title>User : View Jobs</title>
<%@ include file="All_Component/AllCss.jsp" %>
</head>
<body style="background-color: #f0f1f2;">

<c:if test="${empty userobj}">
    <c:redirect url="login.jsp"/>
</c:if>

<%@ include file="All_Component/AllNavbar.jsp" %>

<div class="container">
    <div class="row">
        <div class="col-md-12">

            <h5 class="text-center text-primary">All Jobs</h5>
            <%
                String loc = request.getParameter("loc");
                String cat = request.getParameter("cat");
                String msg = "";

                JobDao dao = new JobDao(DB_Connect.getConn());
                List<Job> list = null;

                if ("lo".equals(loc) && "ca".equals(cat)) {
                    list = new ArrayList<Job>();
                    msg = "Job Not Available";
                } else if ("lo".equals(loc) || "ca".equals(cat)) {
                    list = dao.getJobsAndLocationAndCate(cat, loc);
                } else {
                    list = dao.getJobsAndLocationOrCate(cat, loc);
                }

                if (list.isEmpty()) {
                	%>
                   <h4 class='text-center text-danger'>Job Not Available</h4>
                   <%
                } 
                if(list!=null) {
                    for (Job j : list) {
            %>
                        <div class="card mt-2">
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
                            </div>
                            <h6>Publish Date: <%= j.getPdate().toString() %></h6>
                        </div>
            <%
                    }
                }
            %>
        </div>
    </div>
</div>

</body>
</html>