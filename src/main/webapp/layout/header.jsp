<%@page import="Model.KhachHang.khachhangdao"%>
<%@page import="Model.KhachHang.khachhang"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
   <!DOCTYPE html>
   <html>

   <head>
      <title>Bootstrap Example</title>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <!-- Bootstrap 5.3.3 CSS -->
      <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

      <!-- Bootstrap 5.3.3 JS Bundle (gồm Popper) -->
      <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
   </head>

   <body>
      <nav class="navbar navbar-expand-sm navbar-dark bg-dark" style="margin-bottom: 20px">
         <div class="container-fluid">
            <a class="navbar-brand" href="javascript:void(0)">Công ty sách</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#mynavbar">
               <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="mynavbar">
               <ul class="navbar-nav me-auto">
                  <li class="nav-item">
                     <a class="nav-link" href="tcController">Trang chủ</a>
                  </li>
                  <li class="nav-item">
                     <a class="nav-link" href="giohangController?target='xem'">Giỏ hàng</a>
                  </li>
                  <li class="nav-item">
                     <a class="nav-link" href="thanhtoanController">Thanh toán</a>
                  </li>
                  <li class="nav-item">
                     <a class="nav-link" href="lichsumuaController">Lịch sử mua hàng</a>
                  </li>
                  	<%khachhang un=(khachhang)session.getAttribute("un");
	if(un==null){%>
	<li class="nav-item">
	<a class="nav-link" href="dangnhapController">Đăng nhập</a>
	</li>
	<%}else{ %>
	<li class="nav-item">
	<a class="nav-link" href="#">Xin chào: <%=un.getHoten() %></a>
	</li>
	<%} %>
	<li class="nav-item">
                     <a class="nav-link" href="dangkiController">Đăng kí</a>
                  </li>
                  	
               </ul>
               <form class="d-flex" action="tcController" method="get">
                  <input class="form-control me-2" type="text" placeholder="Search" name="txttk">
                  <button class="btn btn-primary" type="submit">Search</button>
               </form>
            </div>
         </div>
      </nav>
   </body>

   </html>