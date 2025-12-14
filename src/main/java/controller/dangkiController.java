package controller;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Model.KhachHang.khachhang;
import Model.KhachHang.khachhangbo;
import Model.MaHoaMD5;

@WebServlet("/dangkiController")
public class dangkiController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public dangkiController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");

        try {
            RequestDispatcher rds = request.getRequestDispatcher("dangki.jsp");

            // Lấy dữ liệu từ form
            String hoten = request.getParameter("hoten");
            String diachi = request.getParameter("diachi");
            String sodt = request.getParameter("sodt");
            String email = request.getParameter("email");
            String un = request.getParameter("txtun");
            String pass = request.getParameter("pass");

            // Xử lý: nếu rỗng → cho null
            hoten = (hoten == null || hoten.trim().isEmpty()) ? null : hoten;
            diachi = (diachi == null || diachi.trim().isEmpty()) ? null : diachi;
            sodt = (sodt == null || sodt.trim().isEmpty()) ? null : sodt;
            email = (email == null || email.trim().isEmpty()) ? null : email;

            // Mã hóa pass bằng MD5
            if (pass != null && !pass.trim().isEmpty()) {
                pass = MaHoaMD5.md5(pass);
            }

            // Tạo object khachhang
            khachhang c = new khachhang(0, hoten, diachi, sodt, email, un, pass);

            // Gọi BO để thêm KH
            khachhangbo bo = new khachhangbo();
            String kq = bo.DangKi(c);

            if ("OK".equals(kq)) {
                request.setAttribute("success", "Đăng ký thành công!");
            } else {
                request.setAttribute("error", kq);
            }

            rds.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Lỗi hệ thống!");
            request.getRequestDispatcher("dangki.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}
