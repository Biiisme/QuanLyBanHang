package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Model.Loai.loai;
import Model.Loai.loaibo;
import Model.sach.sach;
import Model.sach.sachbo;

/**
 * Servlet implementation class tcController
 */
@WebServlet("/tcController")
public class tcController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public tcController() {
		super();
// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			request.setCharacterEncoding("utf-8");
			response.setCharacterEncoding("utf-8");

			// Khởi tạo các đối tượng cần thiết
			loaibo lbo = new loaibo();
			sachbo sbo = new sachbo();

			// Lấy danh sách loại sách
			request.setAttribute("dsloai", lbo.getloai());

			// Lấy tham số từ URL hoặc form tìm kiếm
			String ml = request.getParameter("ml");
			String key = request.getParameter("txttk");
			String page = request.getParameter("page");
			// Tạo danh sách sách để hiển thị
			ArrayList<sach> ds = new ArrayList<sach>();

//			System.out.printf("====>1" + key);

			if (ml == null) {
				ml = "";
			}
			if (key == null) {
				key = "";
			}
			if (page == null) {
				page = "1";
			}

			ds = sbo.getTimsach(page, ml, key); // mặc định hiển thị tất cả

			// Gửi danh sách sách xuống JSP
			request.setAttribute("dssach", ds);
			request.setAttribute("maloai", ml);
			request.setAttribute("tensach", key);
			request.setAttribute("soLuongSach", sbo.AllSach(ml,key).size());
			// Chỉ forward 1 lần sau khi đã xử lý xong
			RequestDispatcher rd = request.getRequestDispatcher("tc.jsp");
			rd.forward(request, response);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}