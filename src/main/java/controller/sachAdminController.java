package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Model.Loai.loaibo;
import Model.sach.sach;
import Model.sach.sachbo;

@WebServlet("/sachAdminController")
public class sachAdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		response.setCharacterEncoding("utf-8");

		try {
			HttpSession session = request.getSession();

			if (session.getAttribute("admin") == null) {
				response.sendRedirect("dangnhapController");
				return;
			}

			sachbo sbo = new sachbo();
			loaibo lbo = new loaibo();

			String action = request.getParameter("action");

			// THÊM
			if ("add".equals(action)) {
				sbo.addSach(
					request.getParameter("masach"),
					request.getParameter("tensach"),
					request.getParameter("tacgia"),
					Long.parseLong(request.getParameter("soluong")),
					Long.parseLong(request.getParameter("gia")),
					request.getParameter("anh"),
					request.getParameter("maloai")
				);
				response.sendRedirect("sachAdminController");
				return;
			}

			// SỬA
			if ("update".equals(action)) {
				sbo.updateSach(
					request.getParameter("masach"),
					request.getParameter("tensach"),
					request.getParameter("tacgia"),
					Long.parseLong(request.getParameter("soluong")),
					Long.parseLong(request.getParameter("gia")),
					request.getParameter("anh"),
					request.getParameter("maloai")
				);
				response.sendRedirect("sachAdminController");
				return;
			}

			// LẤY SÁCH ĐỂ EDIT
			if ("edit".equals(action)) {
				String masach = request.getParameter("masach");
				
				sach s = sbo.getSachByMa(masach);
				request.setAttribute("sachEdit", s);
				request.setAttribute("dsloai", lbo.getloai());
				request.getRequestDispatcher("sachEdit.jsp").forward(request, response);
				return;
			}

			// XÓA
			if ("delete".equals(action)) {
				sbo.deleteSach(request.getParameter("masach"));
				response.sendRedirect("sachAdminController");
				return;
			}
			// MỞ TRANG THÊM MỚI
			if ("addForm".equals(action)) {
			    request.setAttribute("dsloai", lbo.getloai());
			    request.getRequestDispatcher("sachAdd.jsp").forward(request, response);
			    return;
			}

			// TÌM KIẾM
			String keyTen = request.getParameter("keyTen");
			String keyLoai = request.getParameter("keyLoai");
			String page = request.getParameter("page");
			ArrayList<sach> ds = new ArrayList<sach>();
			
			if (keyTen == null) keyTen = "";
			if (keyLoai == null) keyLoai = "";
			if (page == null) {page = "1";}

			ds = sbo.getTimsach(page, keyLoai, keyTen); // mặc định hiển thị tất cả
			request.setAttribute("dsloai", lbo.getloai());
			
			// Gửi danh sách sách xuống JSP
			request.setAttribute("dssach", ds);
			request.setAttribute("maloai",keyLoai );
			request.setAttribute("tensach", keyTen);
			request.setAttribute("soLuongSach", sbo.AllSach(keyLoai,keyTen).size());
			request.getRequestDispatcher("sachAdmin.jsp").forward(request, response);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
