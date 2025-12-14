<%@page import="Model.giohang.giohang"%>
<%@page import="Model.sach.sach"%>
<%@page import="Model.Loai.loai"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="CSS/tc.css">
</head>
<body>

<!-- Header -->
<%@ include file="layout/header.jsp" %>
<div class="row">
	<div class="col-sm-3">
	<div class="memu-loai">
	
		<% 
    ArrayList<loai> dsloai = (ArrayList<loai>) request.getAttribute("dsloai");
    if (dsloai != null) {
        for (loai L : dsloai) {
%>
    <a href="tcController?ml=<%= L.getMaloai() %>" class="item-loai"><%= L.getTenloai() %></a><hr>
<%
        }
    } else {
%>
    <p class="none">Không có dữ liệu loại sách.</p>
<%
    }
%>

	
	</div>
	</div>

	<div class="col-sm-9">
    <div class="container mt-3">
        <h2>GIỎ HÀNG CỦA BẠN</h2> 
        <div class="table-responsive">      
        <form action="giohangController" method="post">
        <table class="table table-hover align-middle">
            <thead>
                <tr>
                    <th>STT</th>
                    <th>Ảnh</th>
                    <th>Tên sách</th>
                    <th>Số lượng</th>
                    <th>Giá tiền</th>
                    <th>Thành tiền</th>
                    <th>Thao tác</th>
                </tr>
            </thead>
            <tbody>
            <%
                ArrayList<giohang> dsSachGh = (ArrayList<giohang>)request.getAttribute("dsSachGioHang");
                if (dsSachGh != null && !dsSachGh.isEmpty()) {
                    int STT = 1;
                    long tong = 0;
                    for (giohang sach : dsSachGh) {
                        long thanhtien = sach.getThanhtien();
                        tong += thanhtien;
            %>
           
                <tr>
                    <td><%=STT++ %></td>
                    <td><img src="<%=request.getContextPath()%>/<%=sach.getAnh()%>" width="70" height="90"></td>
                    <td><%=sach.getTensach()%></td>
                    <td>
                        <input type="number" name="soluong_<%=sach.getMasach()%>" value="<%=sach.getSoluong()%>" min="1" style="width:60px">
                    </td>
                    <td><%=sach.getGia()%></td>
                    <td><%=thanhtien%></td>
                    <td>
                        <a class="btn btn-danger btn-sm" href="giohangController?target=xoa&masach=<%=sach.getMasach()%>">Trả lại</a>
                    </td>
                </tr>
            <%
                    } // end for
            %>
                <tr>
                    <td colspan="5" class="text-end fw-bold">Tổng tiền:</td>
                    <td colspan="2" class="fw-bold text-danger"><%=tong%> VNĐ</td>
                </tr>
            <%
                } else {
            %>
                <tr>
                    <td colspan="7" class="text-center text-danger">Giỏ hàng trống</td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>

        <div class="d-flex justify-content-between">
            <a href="tcController" class="btn btn-secondary">Tiếp tục mua hàng</a>
            <div>
                <button type="submit" name="target" value="capnhat" class="btn btn-primary">Cập nhật giỏ hàng</button>
                <a href="giohangController?target=xoahet" class="btn btn-warning">Trả lại toàn bộ</a>
                <a href="thanhtoanController" class="btn btn-success">Thanh toán</a>
                 <input type="hidden" name="action" value="xacnhan">
    			<button type="submit">Xác nhận đặt mua</button>
            </div>
        </div>
        </form>
        </div>
    </div>  
</div>

	</div>
</body>
</html>