package controller;

import java.io.IOException;
import Model.Admin.admin;
import Model.Admin.adminbo;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Model.CaptchaGenerator;
import Model.MaHoaMD5;
import Model.KhachHang.khachhang;
import Model.KhachHang.khachhangbo;

@WebServlet("/dangnhapController")
public class dangnhapController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public dangnhapController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");

        try {
            HttpSession session = request.getSession();



            String un = request.getParameter("txtun");
            String rawPass = request.getParameter("txtpass");
            String captchaInput = request.getParameter("txtcaptcha");

            // Lấy demsai từ session
            Integer demsai = (Integer) session.getAttribute("demsai");
            if (demsai == null) demsai = 0;

            // Chỉ hiển thị captcha khi đã sai >= 3 lần
            if (demsai >= 3) {
                String captcha = (String) session.getAttribute("captcha");
                if (captcha == null) {
                    captcha = CaptchaGenerator.generateCaptcha();
                    session.setAttribute("captcha", captcha);
                }
                request.setAttribute("showCaptcha", true);
            }

            // Kiểm tra username/password rỗng
            if (un == null || un.trim().isEmpty() || rawPass == null || rawPass.trim().isEmpty()) {
                request.setAttribute("tb", "Vui lòng nhập tên đăng nhập và mật khẩu!");
                request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
                return;
            }

            // Kiểm tra captcha nếu sai >=3 lần
            if (demsai >= 3) {
                String captcha = (String) session.getAttribute("captcha");
                if (captchaInput == null || !captchaInput.equalsIgnoreCase(captcha)) {
                    request.setAttribute("tb", "Sai mã captcha!");
                    request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
                    return;
                }
            }

            // MD5 hóa pass
            String pass = MaHoaMD5.md5(rawPass);

         // *** KIỂM TRA ADMIN TRƯỚC ***
         adminbo adbo = new adminbo();
         admin ad = adbo.ktDangNhapAD(un, pass);
         

         if (ad != null) {
             // --> Đăng nhập ADMIN
             session.setAttribute("admin", ad);
             session.removeAttribute("demsai");
             session.removeAttribute("captcha");

             // chuyển vào trang admin chính
             response.sendRedirect("adminHomeController");
             return;
         }
            // Kiểm tra đăng nhập
            khachhangbo khbo = new khachhangbo();
            khachhang kh = khbo.ktDangNhap(un, pass);

            if (kh != null) {
                // Đăng nhập thành công
                session.setAttribute("un", kh);
                session.removeAttribute("demsai");
                session.removeAttribute("captcha");

                // Redirect sang trang chủ
                response.sendRedirect("tcController");
            } else {
                // Đăng nhập sai
                demsai++;
                session.setAttribute("demsai", demsai);
                request.setAttribute("tb", "Đăng nhập sai!");

                // Nếu đã sai >=3 lần thì tạo captcha mới
                if (demsai >= 3) {
                    String captcha = CaptchaGenerator.generateCaptcha();
                    session.setAttribute("captcha", captcha);
                    request.setAttribute("showCaptcha", true);
                }

                request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("tb", "Lỗi hệ thống!");
            request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
        }
     
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
