<%@page import="Model.lichsu.lichsu"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">

</head>
<body>
<style>
/* Nút màu xanh - đã trả tiền */
.btn-paid {
    display: inline-block;
    padding: 5px 12px;
    color: white;
    background-color: #28a745; /* xanh bootstrap */
    border-radius: 5px;
    font-weight: bold;
    text-align: center;
    transition: background-color 0.3s, transform 0.2s;
    cursor: pointer;
}

/* Hover nhẹ như button */
.btn-paid:hover {
    background-color: #218838;
    transform: translateY(-2px);
}

/* Nút màu đỏ - chưa trả tiền */
.btn-unpaid {
    display: inline-block;
    padding: 5px 12px;
    color: white;
    background-color: #dc3545; /* đỏ bootstrap */
    border-radius: 5px;
    font-weight: bold;
    text-align: center;
    transition: background-color 0.3s, transform 0.2s;
    cursor: pointer;
}

.btn-unpaid:hover {
    background-color: #c82333;
    transform: translateY(-2px);
}
.disabled-btn {
    opacity: 0.6;           /* mờ đi */
    pointer-events: none;    /* không click được */
    cursor: not-allowed;     /* con trỏ cấm */
}
</style>

<!-- Header -->
<%@ include file="layout/header.jsp" %>
<%
ArrayList<lichsu> ds = (ArrayList<lichsu>) request.getAttribute("ds");
%>

<h2>Lịch sử mua hàng</h2>
<div class="table-responsive">
<table class="table table-bordered" border="1">
<tr><th>Tên sách</th><th>Đơn giá</th><th>Số Lượng</th><th>Thành tiền</th><th>Trạng thái</th><th>Thao tác</th></tr>
<%
for (lichsu item : ds) {
%>
<tr>
<td><%= item.getTenSach() %></td>
<td><%= item.getGia() %></td>
<td><%= item.getSoLuong() %></td>
<td><%= item.getSoLuong()*item.getGia() %></td>
<td>
    <span class="<%= (item.getDamua() == 1) ? "btn-paid" : "btn-unpaid" %>">
        <%= (item.getDamua() == 1) ? "Đã trả tiền" : "Đang đặt mua" %>
    </span>
</td>
<td>
    <a class="btn btn-success btn-sm <%= (item.getDamua() == 1) ? "disabled-btn" : "" %>" 
       href="<%= (item.getDamua() == 1) ? "#" : "lichsumuaController?maHoadon=" + item.getMaHoaDon() %>&target=thanhtoan">
        <i class="bi bi-credit-card"></i> Thanh toán
    </a>
</td>

<td><%=item.getMaHoaDon()%></td>
</tr>
<%
}
%>

</table>
</div>

</body>
</html>