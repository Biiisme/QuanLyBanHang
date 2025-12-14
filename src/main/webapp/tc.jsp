<%@page import="Model.sach.sach"%>
<%@page import="java.util.ArrayList"%>
<%@page import="Model.sach.sachbo"%>
<%@page import="Model.Loai.loai"%>
<%@page import="Model.Loai.loaibo"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<title>Bootstrap Example</title>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<link rel="stylesheet" href="CSS/tc.css">
</head>
<body>

<!-- Header -->
<%@ include file="layout/header.jsp" %>


	<div class="row">
	<div class="col-sm-3">
	<div class="memu-loai">
	
<c:choose>
    <c:when test="${not empty dsloai}">
        <c:forEach var="L" items="${dsloai}">
            <a href="tcController?ml=${L.maloai}" class="item-loai">${L.tenloai}</a>
            <hr>
        </c:forEach>
    </c:when>
    <c:otherwise>
        <p class="none">Không có dữ liệu loại sách.</p>
    </c:otherwise>
</c:choose>

	


	
	</div>
	</div>
	<div class="col-sm-9">
	<div class="row">
	<% 
		ArrayList<sach> dssach= (ArrayList)request.getAttribute("dssach");
	for(sach s: dssach){
	%><div class="col-sm-3">
	<img src="<%=s.getAnh() %>" width="200" height="200" > <br>
	<%=s.getTensach() %> <br>
	<%=s.getTacgia() %> <br>
	<%=s.getGia() %> <br>
	<a href="giohangController?masach=<%=s.getMasach()%>&target=them"> <img src="buynow (1).jpg"> </a>
	</div>
	<%} %>
	<%int soluong= (int)request.getAttribute("soLuongSach"); 
		int pageNumber = soluong/6;
	%>
		
	<% if(dssach.size()%6 !=0)
		 pageNumber =+1;
		%>
	
	</div>
	<div class="d-flex justify-content-center my-3">
	<ul class="pagination" >
	<%
		String tenSach =(String) request.getAttribute("tensach");
		String maLoai =(String) request.getAttribute("maloai");
	%>
    <%for(int i=1;i<=pageNumber;i++){%>
    <li class="page-item" style= "justify-content: center"><a class="page-link" href="tcController?page=<%=i%>&ml=<%=maLoai%>&txttk=<%=tenSach%>"><%=i %></a></li>
    <% }%>
    
    
  </ul>
  </div>
	</div>
	 
	</div>
	</body>
	</html>
