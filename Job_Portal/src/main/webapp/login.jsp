<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login page</title>
    <%@include file="All_Component/AllCss.jsp" %>
</head>
<body style="background-color:#f0f1f2;">
    <%@include file="All_Component/AllNavbar.jsp" %>

    <div class="container-fluid">
        <div class="row p-5">
            <div class="col-md-4 offset-md-4">
                <div class="card">
                    <div class="card-body">
                        <div class="text-center">
                            <i class="fa fa-user-plus fa-2x" aria-hidden="true"></i>
                            <h5>Login Page</h5>
                        </div>

                      
                        <c:if test="${not empty succMsg}">
                            <h4 class="text-center text-danger">${succMsg}</h4>
                            <c:remove var="succMsg"/>
                        </c:if>

                    
                        <form action="${pageContext.request.contextPath}/login" method="post">
                            <div class="form-group">
                                <label>Enter Email</label>
                                <input type="email" required="required" class="form-control"
                                       id="exampleInputEmail" aria-describedby="emailHelp" name="email">
                            </div>

                            <div class="form-group">
                                <label for="exampleInputPassword1">Enter Password</label>
                                <input type="password" class="form-control"
                                       id="exampleInputPassword1" name="password">
                            </div>

                            <button type="submit" class="btn btn-primary badge-pill btn-block">
                                Login
                            </button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>