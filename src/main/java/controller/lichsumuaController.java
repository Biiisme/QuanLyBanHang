package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Model.KhachHang.khachhang;
import Model.lichsu.lichsu;
import Model.lichsu.lichsubo;
import Model.lichsu.lichsudao;

/**
 * Servlet implementation class lichsumuaController
 */
@WebServlet("/lichsumuaController")
public class lichsumuaController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public lichsumuaController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		khachhang kh = (khachhang) session.getAttribute("un");
		if(kh == null) {
			response.sendRedirect("dangnhap.jsp");
			return;
		}
		
		String target=request.getParameter("target");
		if (target != null) {
			try {
				lichsubo lsbo = new lichsubo();
				String maCTHD=request.getParameter("maHoadon");
				long ma = Long.parseLong(maCTHD); // chuyển String -> long
				lsbo.updateTrangThai(ma);
				response.sendRedirect("lichsumuaController");
		        return;
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
		}
		
		try {
            lichsudao lsDao = new lichsudao();
            ArrayList<lichsu> ds = lsDao.getLichSu(kh.getMakh());
            request.setAttribute("ds", ds);
            RequestDispatcher rd = request.getRequestDispatcher("lichsumuahang.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
