<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="Model.Admin.admin" %>
<%
    admin ad = (admin) session.getAttribute("admin");
    if (ad == null) {
        response.sendRedirect("dangnhapAdminController");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Trang quản trị - Công ty sách</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    .sidebar {
        height: 100vh;
        background: #343a40;
        padding-top: 20px;
    }
    .sidebar a {
        color: white;
        padding: 12px 20px;
        display: block;
        text-decoration: none;
    }
    .sidebar a:hover {
        background: #495057;
    }
</style>
</head>

<body class="bg-light">



<div class="container-fluid">
    <div class="row">

        <!-- SIDEBAR ADMIN (chỉ dành cho PC, KHÔNG MOBILE) -->
        <nav class="col-md-3 col-lg-2 sidebar">
            <h4 class="text-white text-center">QUẢN TRỊ</h4>
            <hr class="text-white">

            <a href="adminHomeController">🏠 Trang chủ Admin</a>
            <a href="loaiAdminController">📦 Quản lý Loại </a>
            <a href="sachAdminController">📚 Quản lý Sách</a>
            <a href="xacnhandonController">🧾 Xác nhận đơn hàng</a>
            <a href="hoadonController">💳 Hóa đơn đã thanh toán</a>
            <a href="thongkeController">📊 Thống kê</a>
            
            <a href="dangxuatAdminController" class="text-danger fw-bold mt-3">🚪 Đăng xuất</a>
        </nav>

        <!-- MAIN CONTENT -->
        <main class="col-md-9 col-lg-10 px-4 py-4">

            <h2 class="fw-bold mb-4">👋 Chào mừng, <%= ad.getHoten() %></h2>

            <!-- Dashboard -->
            
        </main>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
