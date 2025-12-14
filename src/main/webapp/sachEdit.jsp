<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="Model.sach.sach"%>
<%@ page import="Model.Loai.loai"%>

<%
    sach s = (sach) request.getAttribute("sachEdit");
    ArrayList<loai> dsloai = (ArrayList<loai>) request.getAttribute("dsloai");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sửa Sách</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%= request.getContextPath() %>/CSS/admin.css">
</head>

<body class="bg-light"><div class="container-fluid">
  <div class="row">

    <%@ include file="layout/Sidebar.jsp" %>

    <main class="col-md-9 col-lg-10 p-4">

	<div class="container mt-4 col-md-6">
	
	    <h3 class="mb-4 fw-bold text-warning">✏ Sửa Sách</h3>
	
	    <form action="sachAdminController?action=update" method="post">
	
	        <input type="hidden" name="masach" value="<%= s.getMasach() %>">
	
	        <div class="mb-2">
	            <label>Tên sách</label>
	            <input type="text" name="tensach" class="form-control" value="<%= s.getTensach() %>" required>
	        </div>
	
	        <div class="mb-2">
	            <label>Tác giả</label>
	            <input type="text" name="tacgia" class="form-control" value="<%= s.getTacgia() %>" required>
	        </div>
	
	        <div class="mb-2">
	            <label>Số lượng</label>
	            <input type="number" name="soluong" class="form-control" value="<%= s.getSoluong() %>" required>
	        </div>
	
	        <div class="mb-2">
	            <label>Giá</label>
	            <input type="number" name="gia" class="form-control" value="<%= s.getGia() %>" required>
	        </div>
	
	        <div class="mb-2">
	            <label>Ảnh (tên file)</label>
	            <input type="text" name="anh" class="form-control" value="<%= s.getAnh() %>" required>
	        </div>
	
	        <div class="mb-2">
	            <label>Loại</label>
	            <select name="maloai" class="form-control">
	                <% for (loai l : dsloai) { %>
	                <option value="<%= l.getMaloai() %>" <%= l.getMaloai().equals(s.getMaloai()) ? "selected" : "" %>>
	                    <%= l.getTenloai() %>
	                </option>
	                <% } %>
	            </select>
	        </div>
	
	        <button class="btn btn-warning w-100 mt-3">Cập nhật</button>
	
	    </form>
	
		</div>
		</main>
	
	  </div>
	</div>
</body>
</html>
