<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register</title>

    <link rel="stylesheet" href="CSS/Login.css">
    <link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>
</head>
<body style="background: url(Img/Login_bg_lg.png) repeat-x;">

<div class="wrapper">
    <form action="dangkiController" method="get">
        <h1>Sign Up</h1>

        <div class="input-box">
            <input type="text" name="txtun" placeholder="Tên đăng nhập" required>
            <i class='bx bxs-user'></i>
        </div>

        <div class="input-box">
            <input type="password" name="pass" placeholder="Password" required>
            <i class='bx bxs-lock-alt'></i>
        </div>

        <div class="input-box">
            <input type="text" name="hoten" placeholder="Họ tên" required>
        </div>

        <div class="input-box">
            <input type="text" name="diachi" placeholder="Địa chỉ">
        </div>

        <div class="input-box">
            <input type="text" name="sodt" placeholder="Số điện thoại">
        </div>

        <div class="input-box">
            <input type="email" name="email" placeholder="Email">
        </div>

        <button type="submit" class="btn">Sign Up</button>

        <div class="register-link">
            <p>Đã có tài khoản? <a href="dangnhapController">Login</a></p>
        </div>
    </form>
</div>

</body>
</html>
