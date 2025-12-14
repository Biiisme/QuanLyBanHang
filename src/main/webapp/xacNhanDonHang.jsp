<%@page import="Model.HoaDon.hoadon"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Xác nhận đơn hàng</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%= request.getContextPath() %>/CSS/admin.css">
</head>

<body class="bg-light">
<div class="container-fluid">
  <div class="row">

    <%@ include file="layout/Sidebar.jsp" %>

    <main class="col-md-9 col-lg-10 p-4">
      <div class="container mt-4 col-md-13">


    <h2 class="mb-4 fw-bold text-success">🧾 Xác nhận đơn hàng</h2>

   
    <!-- DANH SÁCH HÓA ĐƠN -->
    <div class="table-responsive bg-white shadow-sm p-3 rounded">
        <table class="table table-bordered text-center align-middle">
            <thead class="table-success">
                <tr>
                    <th>Mã hóa đơn</th>
                    <th>Tên khách hàng</th>
                    <th>Tổng tiền</th>
                    <th>Địa chỉ</th>
                    <th>Thời gian</th>
                    <th>Tình trạng</th>
                    <th>Hành động</th>
                </tr>
            </thead>
			<%
				ArrayList<hoadon> ds = (ArrayList<hoadon>) request.getAttribute("dsHoaDon");
			%>
            <tbody>
            <% if (ds != null)
                for (hoadon item : ds) { %>
                <tr>
                    <td><%= item.getMaHoaDon() %></td>
                    <td><%= item.getTenKhachHang() %></td>
                    <td><%= item.getTongTien() %></td>
                    <td><%= item.getDiaChi() %></td>
                    <td><%= item.getNgayMua()%></td>
                    <td> 
                    <%
                    	if(item.getDaMua()==1){
                    %>
                    <a class="btn btn-success btn-sm disabled-btn" 
				       href="#">
				        <i class="bi bi-credit-card"></i> Đã xác nhận
				    </a>
				    <%
                    	}else{	
				    %>
				     <a class="btn btn-danger btn-sm disabled-btn" 
				       href="#">
				        <i class="bi bi-credit-card"></i> Chưa xác nhận
				    </a>
				    <%} %>
				    </td>

                    <td>
                        <button type="button"
						        class="btn btn-warning btn-sm"
						        onclick="xemChiTiet(<%= item.getMaHoaDon() %>)">
						    Xem
						</button>
                        <a href="xacnhandonController?action=delete&maHoaDon=<%= item.getMaHoaDon() %>"
                           class="btn btn-danger btn-sm"
                           onclick="return confirm('Xóa sách này?')">Xóa</a>
                    </td>
                </tr>
            <% } %>
            </tbody>

        </table>
    </div>
</div>
    </main>

  </div>
</div>


<div class="modal fade" id="chiTietModal" tabindex="-1">
  <div class="modal-dialog modal-lg">
    <div class="modal-content">

      <div class="modal-header">
        <h5 class="modal-title">📦 Chi tiết hóa đơn</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
      </div>

      <div class="modal-body">
        <table class="table table-bordered text-center">
          <thead class="table-success">
            <tr>
              <th>Tên sách</th>
              <th>Số lượng</th>
              <th>Giá</th>
              <th>Thành tiền</th>
              <th>Trạng thái</th>
            </tr>
          </thead>
          <tbody id="cthdBody">
          </tbody>
        </table>
      </div>

      <div class="modal-footer">
        <button class="btn btn-success" onclick="xacNhanDon()">✔ Xác nhận đơn hàng</button>
        <button class="btn btn-secondary" data-bs-dismiss="modal">Đóng</button>
      </div>

    </div>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
<script>
let currentMaHoaDon = null;
function xemChiTiet(maHoaDon) {
	currentMaHoaDon = maHoaDon;
    fetch("xacnhandonController?action=detail&maHoaDon=" + maHoaDon)
        .then(res => res.json())
        .then(data => {
            let html = "";
            data.forEach(item => {
            	html += "<tr>"
            	      + "<td>" + item.tenSach + "</td>"
            	      + "<td>" + item.soLuong + "</td>"
            	      + "<td>" + item.gia.toLocaleString() + " vnđ</td>"
            	      + "<td>" + (item.soLuong * item.gia).toLocaleString() + " vnđ</td>"
            	      + "<td>" + (item.tinhTrang == 1 ? "Đã thanh toán" : "Chưa thanh toán") + "</td>"
            	      + "</tr>";
            });

            document.getElementById("cthdBody").innerHTML = html;
            new bootstrap.Modal(document.getElementById("chiTietModal")).show();
        });
}
function xacNhanDon() {
    if (!currentMaHoaDon) return;

    if (!confirm("Xác nhận đơn hàng này?")) return;

    fetch("xacnhandonController?action=confirm&maHoaDon=" + currentMaHoaDon)
        .then(() => location.reload());
}
</script>

</body>

</html>
