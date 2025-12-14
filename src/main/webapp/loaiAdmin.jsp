<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="Model.Loai.loai"%>

<%
    ArrayList<loai> ds = (ArrayList<loai>) request.getAttribute("dsloai");
    String message = request.getParameter("message") != null ? request.getParameter("message") : "";
    String key = request.getParameter("key") == null ? "" : request.getParameter("key");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Quản lý Loại</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%= request.getContextPath() %>/CSS/admin.css">

</head>

<body class="bg-light">
<div class="container-fluid">
  <div class="row">

    <%@ include file="layout/Sidebar.jsp" %>

    <main class="col-md-9 col-lg-10 p-4">
<div class="container mt-4">

    <h2 class="mb-4 fw-bold text-primary">📦 Quản lý Loại Sách</h2>

    <!-- TOAST THÔNG BÁO -->
    <% if (!message.equals("")) { %>
    <div class="toast show position-fixed top-0 end-0 m-3" role="alert">
        <div class="toast-header bg-primary text-white">
            <strong class="me-auto">Thông báo</strong>
            <button type="button" class="btn-close" data-bs-dismiss="toast"></button>
        </div>
        <div class="toast-body"><%= message %></div>
    </div>
    <% } %>

    <!-- FORM TÌM KIẾM -->
    <form method="get" action="loaiAdminController" class="row g-2 mb-4">
        <div class="col-sm-8">
            <input type="text" name="key" value="<%= key %>" class="form-control" placeholder="Tìm theo mã hoặc tên loại...">
        </div>
        <div class="col-sm-4">
            <button class="btn btn-primary w-100">Tìm kiếm</button>
        </div>
    </form>

    <!-- FORM THÊM LOẠI -->
    <form method="post" action="loaiAdminController" class="row g-2 mb-4 p-3 bg-white shadow-sm rounded">
        <h5 class="fw-bold">➕ Thêm Loại</h5>

        <input type="hidden" name="action" value="add">

        <div class="col-sm-4">
            <input type="text" name="maloai" class="form-control" placeholder="Mã loại" required>
        </div>

        <div class="col-sm-5">
            <input type="text" name="tenloai" class="form-control" placeholder="Tên loại" required>
        </div>

        <div class="col-sm-3">
            <button class="btn btn-success w-100">Thêm</button>
        </div>
    </form>

    <!-- BẢNG DANH SÁCH LOẠI -->
    <div class="table-responsive bg-white shadow-sm rounded p-3">
        <table class="table table-bordered text-center align-middle">
            <thead class="table-primary">
                <tr>
                    <th>Mã loại</th>
                    <th>Tên loại</th>
                    <th>Hành động</th>
                </tr>
            </thead>

            <tbody>
            <% if (ds != null)
                for (loai l : ds) { %>
                <tr>
                    <td><%= l.getMaloai() %></td>
                    <td><%= l.getTenloai() %></td>
                    <td>
                        <button class="btn btn-warning btn-sm"
                            onclick="openEdit('<%= l.getMaloai() %>', '<%= l.getTenloai() %>')">
                            Sửa
                        </button>

                        <a href="loaiAdminController?action=delete&maloai=<%= l.getMaloai() %>"
                           class="btn btn-danger btn-sm"
                           onclick="return confirm('Xóa loại này?')">Xóa</a>
                    </td>
                </tr>
            <% } %>
            </tbody>
        </table>
    </div>
</div>

<!-- MODAL SỬA -->
<div class="modal fade" id="editModal">
  <div class="modal-dialog">
    <form method="post" action="loaiAdminController" class="modal-content">
      <div class="modal-header bg-warning">
        <h5 class="modal-title">✏ Sửa Loại</h5>
        <button class="btn-close" data-bs-dismiss="modal"></button>
      </div>

      <div class="modal-body">
        <input type="hidden" name="action" value="update">

        <label>Mã loại</label>
        <input type="text" id="edit_maloai" name="maloai" class="form-control" readonly>

        <label class="mt-2">Tên loại</label>
        <input type="text" id="edit_tenloai" name="tenloai" class="form-control" required>
      </div>

      <div class="modal-footer">
        <button class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
        <button class="btn btn-primary">Lưu thay đổi</button>
      </div>

    </form>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<script>
function openEdit(maloai, tenloai) {
    document.getElementById("edit_maloai").value = maloai;
    document.getElementById("edit_tenloai").value = tenloai;

    var modal = new bootstrap.Modal(document.getElementById('editModal'));
    modal.show();
}
</script>
</main>

  </div>
</div>
</body>
</html>
