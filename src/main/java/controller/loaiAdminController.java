package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Model.Loai.loaibo;
import Model.Loai.loai;

@WebServlet("/loaiAdminController")
public class loaiAdminController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public loaiAdminController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");

        loaibo lbo = new loaibo();

        String action = request.getParameter("action");
        String message = "";
        ArrayList<loai> ds = null;

        try {
            // SEARCH
            String key = request.getParameter("key");
            if (key != null && !key.equals("")) {
                ds = lbo.searchLoai(key);
            } else {
                ds = lbo.getloai();
            }

            // DELETE
            if ("delete".equals(action)) {
                String maloai = request.getParameter("maloai");

                if (lbo.deleteLoai(maloai) > 0)
                    message = "Xóa thành công!";
                else
                    message = "Xóa thất bại!";
            }

            // EDIT LOAD
            if ("edit".equals(action)) {
                String maloai = request.getParameter("maloai");
                for (loai l : ds) {
                    if (l.getMaloai().equals(maloai)) {
                        request.setAttribute("loaiEdit", l);
                        break;
                    }
                }
            }

        } catch (Exception e) {
            message = "Lỗi xử lý!";
            e.printStackTrace();
        }

        request.setAttribute("dsloai", ds);
        request.setAttribute("message", message);

        request.getRequestDispatcher("loaiAdmin.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");

        loaibo lbo = new loaibo();

        String action = request.getParameter("action");
        String message = "";

        try {

            // ADD
            if ("add".equals(action)) {
                String maloai = request.getParameter("maloai");
                String tenloai = request.getParameter("tenloai");

                if (lbo.addLoai(maloai, tenloai) > 0)
                    message = "Thêm thành công!";
                else
                    message = "Thêm thất bại!";
            }

            // UPDATE
            if ("update".equals(action)) {
                String maloai = request.getParameter("maloai");
                String tenloai = request.getParameter("tenloai");

                if (lbo.updateLoai(maloai, tenloai) > 0)
                    message = "Cập nhật thành công!";
                else
                    message = "Cập nhật thất bại!";
            }

        } catch (Exception e) {
            message = "Lỗi xử lý!";
            e.printStackTrace();
        }

        // redirect để tránh lỗi F5
        response.sendRedirect("loaiAdminController?message=" + java.net.URLEncoder.encode(message, "UTF-8"));
    }
}
