<meta charset="UTF-8">
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%@ page import="Model.Admin.admin" %>
<%
    admin ad = (admin) session.getAttribute("admin");
    if (ad == null) {
        response.sendRedirect("dangnhapAdminController");
        return;
    }
%>

<nav class="col-md-3 col-lg-2 sidebar">
    <h4 class="text-white text-center">QUẢN TRỊ</h4>
    <hr class="text-white">

    <a href="adminHomeController">🏠 Trang chủ Admin</a>
    <a href="loaiAdminController">📦 Quản lý Loại</a>
    <a href="sachAdminController">📚 Quản lý Sách</a>
    <a href=xacnhandonController>🧾 Xác nhận đơn hàng</a>
    <a href="hoadonController">💳 Hóa đơn đã thanh toán</a>
    <a href="thongkeController">📊 Thống kê</a>

    <a href="dangxuatAdminController" class="text-danger fw-bold mt-3">🚪 Đăng xuất</a>
</nav>
