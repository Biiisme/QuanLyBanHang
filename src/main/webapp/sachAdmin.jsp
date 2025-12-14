<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="Model.sach.sach"%>
<%@ page import="Model.Loai.loai"%>

<%
    ArrayList<sach> dssach = (ArrayList<sach>) request.getAttribute("dssach");
    ArrayList<loai> dsloai = (ArrayList<loai>) request.getAttribute("dsloai");

    String keyTen = request.getParameter("keyTen") == null ? "" : request.getParameter("keyTen");
    String keyLoai = request.getParameter("keyLoai") == null ? "" : request.getParameter("keyLoai");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Quản lý Sách</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%= request.getContextPath() %>/CSS/admin.css">

</head>

<body class="bg-light">
<div class="container-fluid">
  <div class="row">

    <%@ include file="layout/Sidebar.jsp" %>

    <main class="col-md-9 col-lg-10 p-4">
        <div class="container mt-4">

    <h2 class="mb-4 fw-bold text-success">📚 Quản lý Sách</h2>

    <!-- FORM TÌM KIẾM -->
    <form method="get" action="sachAdminController" class="row g-2 mb-4">
        <div class="col-sm-4">
            <input type="text" name="keyTen" value="<%= keyTen %>" class="form-control" placeholder="Tìm theo tên sách...">
        </div>

        <div class="col-sm-4">
            <select name="keyLoai" class="form-control">
                <option value="">-- Chọn loại --</option>
                <% 
                    if (dsloai != null)
                    for (loai l : dsloai) {
                %>
                    <option value="<%= l.getMaloai() %>" <%= l.getMaloai().equals(keyLoai) ? "selected" : "" %> >
                        <%= l.getTenloai() %>
                    </option>
                <% } %>
            </select>
        </div>

        <div class="col-sm-4">
            <button class="btn btn-primary w-100">Tìm kiếm</button>
        </div>
    </form>

    <!-- LINK THÊM SÁCH -->
    <a href="sachAdminController?action=addForm" class="btn btn-success mb-3">➕ Thêm Sách</a>

    <!-- DANH SÁCH SÁCH -->
    <div class="table-responsive bg-white shadow-sm p-3 rounded">
        <table class="table table-bordered text-center align-middle">
            <thead class="table-success">
                <tr>
                    <th>Mã sách</th>
                    <th>Tên sách</th>
                    <th>Tác giả</th>
                    <th>Số lượng</th>
                    <th>Giá</th>
                    <th>Ảnh</th>
                    <th>Loại</th>
                    <th>Hành động</th>
                </tr>
            </thead>

            <tbody>
            <% if (dssach != null)
                for (sach s : dssach) { %>
                <tr>
                    <td><%= s.getMasach() %></td>
                    <td><%= s.getTensach() %></td>
                    <td><%= s.getTacgia() %></td>
                    <td><%= s.getSoluong() %></td>
                    <td><%= s.getGia() %></td>

                    <td>
                        <img src="images/<%= s.getAnh() %>" width="60">
                    </td>

                    <td><%= s.getMaloai() %></td>

                    <td>
                        <a href="sachAdminController?action=edit&masach=<%= s.getMasach() %>" class="btn btn-warning btn-sm">Sửa</a>

                        <a href="sachAdminController?action=delete&masach=<%= s.getMasach() %>"
                           class="btn btn-danger btn-sm"
                           onclick="return confirm('Xóa sách này?')">Xóa</a>
                    </td>
                </tr>
            <% } %>
            </tbody>

        </table>
    </div>
	<%	int soluong= (int)request.getAttribute("soLuongSach"); 
		int pageNumber = soluong/6;
		if(dssach.size()%6 !=0)
		pageNumber =+1;
	%>
	<div class="d-flex justify-content-center my-3">
		<ul class="pagination" >
		<%
		String tenSach =(String) request.getAttribute("tensach");
		String maLoai =(String) request.getAttribute("maloai");
		%>
	    <%for(int i=1;i<=pageNumber;i++){%>
	    	<li class="page-item" style= "justify-content: center"><a class="page-link" href="sachAdminController?page=<%=i%>&keyLoai=<%=maLoai%>&keyTen=<%=tenSach%>"><%=i %></a></li>
	    <%}%>
    	</ul>
  	</div>
</div>
    </main>

  </div>
</div>



</body>
</html>
