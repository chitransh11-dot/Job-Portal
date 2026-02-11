<%@ page import="java.util.List" %>
<%@ page import="com.dao.JobDao" %>
<%@ page import="com.entity.Job" %>
<%@ page import="com.db.DB_Connect" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Job Portal</title>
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

          
            <c:if test="${not empty succMsg}">
                <h4 class="text-center text-danger">${succMsg}</h4>
                <c:remove var="succMsg"/>
            </c:if>

        
            <div class="card">
                <div class="card-body">
                    <form class="form-inline" action="more_view.jsp" method="get">
                        
                       
<div class="form-group col-md-5 mt-1">
                            <h5>Location</h5>
                        </div>
                        <div class="form-group col-md-4 mt-1">
                            <h5>Category</h5>
                        </div>
                         <div class="form-group col-md-5">
                            <select name="loc" class="custom-select" id="inlineFormCustomSelectPref">
                                <option value="" selected>Choose...</option>
                                <option value="Chennai">Chennai</option>
                                <option value="Lucknow">Lucknow</option>
                                <option value="Delhi">Delhi</option>
                                <option value="Noida">Noida</option>
                                <option value="Gurugram">Gurugram</option>
                            </select>
                        </div>
                        <div class="form-group col-md-5">
                            <select name="cat" class="custom-select" id="inlineFormCustomSelectPref">
                                <option value="" selected>Choose...</option>
                                <option value="IT">IT</option>
                                <option value="Developer">Developer</option>
                                <option value="Banking">Banking</option>
                                <option value="Engineer">Engineer</option>
                                <option value="Teacher">BPO</option>
                            </select>
                        </div>

                        <button class="btn btn-success ml-2">Submit</button>
                    </form>
                </div>
            </div>

          
            <%
                JobDao dao = new JobDao(DB_Connect.getConn());
                List<Job> list = dao.getAllJobsForUser(); // use correct DAO method
                for (Job j : list) {
            %>
            <div class="card mt-2">
                <div class="card-body">
                    <div class="text-center text-primary">
                        <i class="far fa-clipboard fa-2x"></i>
                    </div>
                    <h6><%= j.getTitle() %></h6>
                    <%
                        String desc = j.getDescription();
                        if (desc != null && desc.length() <= 120) {
                    %>
                        <p><%= desc %></p>
                    <%
                        } else {
                    %>
                        <p><%= desc.substring(0, 120) %>...</p>
                    <%
                        }
                    %>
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
                    <div class="text-center">
                        <a href="one_view.jsp?id=<%= j.getId() %>"
                           class="btn btn-sm bg-success text-white">View More</a>
                    </div>
                </div>
            </div>
            <%
                }
            %>
        </div>
    </div>
</div>

</body>
</html>