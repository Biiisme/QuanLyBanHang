<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    Boolean showCaptcha = (Boolean) request.getAttribute("showCaptcha");
    String captchaCode = (String) session.getAttribute("captcha");
    String err = (String) request.getAttribute("err");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đăng nhập hệ thống</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body {
        background: #f5f6fa;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    .login-box {
        width: 400px;
        padding: 30px;
        background: white;
        border-radius: 12px;
        box-shadow: 0px 0px 12px rgba(0,0,0,0.1);
    }

    .captcha-box {
        background: #eee;
        padding: 8px 12px;
        font-weight: bold;
        display: inline-block;
        margin-top: 5px;
    }
</style>

</head>

<body>

<div class="login-box">

    <h3 class="text-center mb-4">🔐 Đăng nhập hệ thống</h3>

    <form action="dangnhapController" method="get">

        <div class="mb-3">
            <label class="form-label">Tên đăng nhập</label>
            <input type="text" name="txtun" class="form-control"
                   value="<%= request.getAttribute("msv") == null ? "" : (String)request.getAttribute("msv") %>"
                   required>
        </div>

        <div class="mb-3">
            <label class="form-label">Mật khẩu</label>
            <input type="password" name="txtpass" class="form-control" required>
        </div>

        <% if (showCaptcha != null && showCaptcha) { %>
            <div class="mb-3">
                <label class="form-label">Mã xác nhận</label>
                <input type="text" name="txtcaptcha" class="form-control" required>
                <div class="captcha-box"><%= captchaCode %></div>
            </div>
        <% } %>

        <% if (err != null) { %>
            <div class="alert alert-danger py-2"><%= err %></div>
        <% } %>

        <button class="btn btn-primary w-100 mt-2">Đăng nhập</button>
    </form>

</div>

</body>
</html>
