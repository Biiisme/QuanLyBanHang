package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Model.Admin.admin;
import Model.ThongKe.thongkeBO;
import Model.ThongKe.thongkeDao;

/**
 * Servlet implementation class thongkeController
 */
@WebServlet("/thongkeController")
public class thongkeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public thongkeController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");

        HttpSession session = request.getSession();

        // Lấy admin từ session
        admin ad = (admin) session.getAttribute("admin");

        // Nếu chưa đăng nhập → quay về trang đăng nhập
        if (ad == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        }
        
        thongkeBO tkBo = new thongkeBO();
        try {
			request.setAttribute("thongKe", tkBo.getThongKe());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			request.setAttribute("sachTheoLoai", tkBo.getSachLoai());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			request.setAttribute("topSach", tkBo.getTopSach());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    
        request.getRequestDispatcher("thongke.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
