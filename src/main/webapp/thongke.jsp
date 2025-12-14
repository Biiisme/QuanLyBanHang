<%@page import="java.text.NumberFormat"%>
<%@page import="java.util.ArrayList"%>
<%@page import="Model.ThongKe.topSach"%>
<%@page import="Model.ThongKe.sachLoai"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="Model.ThongKe.thongke"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Thống kê</title>
</head>
 <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- ChartJS -->
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/CSS/admin.css">

    <style>
        body {
            background: #f4f6f9;
        }
        .stat-card {
            border-radius: 12px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.08);
        }
        .stat-card h5 {
            color: #6c757d;
        }
        .stat-value {
            font-size: 26px;
            font-weight: bold;
        }
    </style>
</head>

<body class="bg-light">
<div class="container-fluid">
  <div class="row">

    <%@ include file="layout/Sidebar.jsp" %>
	<main class="col-md-9 col-lg-10 p-4">

<div class="container mt-4 col-md-10">

    <!-- TIÊU ĐỀ -->
    <h2 class="mb-4">📊 Thống kê quản lý sách</h2>

    <!-- OVERVIEW -->
    <%
    	thongke tk = (thongke)request.getAttribute("thongKe");
	    ArrayList<sachLoai> dsLoai = (ArrayList<sachLoai>) request.getAttribute("sachTheoLoai");
	    ArrayList<topSach> dsTop = (ArrayList<topSach>) request.getAttribute("topSach");

	    NumberFormat nf = NumberFormat.getInstance();
    %>
	    
	<div class="row g-3 mb-4">
	    <div class="col-md-3">
	        <div class="card stat-card p-3">
	            <h5>Tổng đầu sách</h5>
	            <div class="stat-value"><%= nf.format(tk.getTongSach()) %></div>
	        </div>
	    </div>
	    <div class="col-md-3">
	        <div class="card stat-card p-3">
	            <h5>Đã bán</h5>
	            <div class="stat-value text-success"><%= nf.format(tk.getSoSachDaBan()) %></div>
	        </div>
	    </div>
	    <div class="col-md-3">
	        <div class="card stat-card p-3">
	            <h5>Số loại</h5>
	            <div class="stat-value text-warning"><%= nf.format(tk.getTongLoai()) %></div>
	        </div>
	    </div>
	    <div class="col-md-3">
	        <div class="card stat-card p-3">
	            <h5>Doanh thu</h5>
	            <div class="stat-value text-danger"><%= nf.format(tk.getDoanhThu()) %> vnd</div>
	        </div>
	    </div>
	</div>

    <!-- BIỂU ĐỒ -->
    <div class="row mb-4">
        <div class="col-md-6">
            <div class="card p-3">
                <h5>📚 Số sách theo loại</h5>
                <canvas id="loaiSachChart"></canvas>
            </div>
        </div>

        <div class="col-md-6">
            <div class="card p-3">
                <h5>🔥 Top sách bán chạy</h5>
                <canvas id="topSachChart"></canvas>
            </div>
        </div>
    </div>
	
  
	</div>
	</main>
	</div>
</div>

<!-- SCRIPT BIỂU ĐỒ -->
<script>
	const loaiLabels = [
	    <% for (int i = 0; i < dsLoai.size(); i++) { %>
	        "<%= dsLoai.get(i).getTenLoai() %>"<%= (i < dsLoai.size()-1) ? "," : "" %>
	    <% } %>
	];
	
	const loaiData = [
	    <% for (int i = 0; i < dsLoai.size(); i++) { %>
	        <%= dsLoai.get(i).getSoSach() %><%= (i < dsLoai.size()-1) ? "," : "" %>
	    <% } %>
	];
	
	new Chart(document.getElementById('loaiSachChart'), {
	    type: 'pie',
	    data: {
	        labels: loaiLabels,
	        datasets: [{
	            data: loaiData,
	        }]
	    }
	});
	
    const topLabels = [
        <% for (int i = 0; i < dsTop.size(); i++) { %>
            "<%= dsTop.get(i).getTenSach() %>"<%= (i < dsTop.size()-1) ? "," : "" %>
        <% } %>
    ];

    const topData = [
        <% for (int i = 0; i < dsTop.size(); i++) { %>
            <%= dsTop.get(i).getSoLuongBan() %><%= (i < dsTop.size()-1) ? "," : "" %>
        <% } %>
    ];

    new Chart(document.getElementById('topSachChart'), {
        type: 'bar',
        data: {
            labels: topLabels,
            datasets: [{
                data: topData,
            }]
        }
    });
</script>

</body>
</html>