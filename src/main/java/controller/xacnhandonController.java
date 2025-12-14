package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Model.Admin.admin;
import Model.HoaDon.hoadondao;
import Model.lichsu.lichsu;
import Model.lichsu.lichsubo;

/**
 * Servlet implementation class xacnhandonController
 */
@WebServlet("/xacnhandonController")
public class xacnhandonController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public xacnhandonController() {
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
        hoadondao hdDao = new hoadondao();
		try {
			request.setAttribute("dsHoaDon", hdDao.getLisHoaDon());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		 String action = request.getParameter("action");

	    if ("detail".equals(action)) {
	        int maHoaDon = Integer.parseInt(request.getParameter("maHoaDon"));

	        lichsubo lsBo = new lichsubo();
	        ArrayList<lichsu> dsCT;
			try {
				dsCT = lsBo.getlichsuHd(maHoaDon);
				response.setContentType("application/json;charset=UTF-8");
		        PrintWriter out = response.getWriter();

		        // trả JSON thủ công (đơn giản)
		        out.print("[");
		        for (int i = 0; i < dsCT.size(); i++) {
		            lichsu ct = dsCT.get(i);
		            out.print("{");
		            out.print("\"tenSach\":\"" + ct.getTenSach() + "\",");
		            out.print("\"soLuong\":" + ct.getSoLuong() + ",");
		            out.print("\"gia\":" + ct.getGia() + ",");
		            out.print("\"tinhTrang\":" + ct.getDamua());
		            out.print("}");
		            if (i < dsCT.size() - 1) out.print(",");
		        }
		        out.print("]");
		        out.close();
		        return;
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }
	    if ("confirm".equals(action)) {
	        int maHoaDon = Integer.parseInt(request.getParameter("maHoaDon"));

	        try {
	            hdDao.xacNhanHoaDon(maHoaDon);
	            response.setStatus(200);
	            return;
	        } catch (Exception e) {
	            response.setStatus(500);
	            e.printStackTrace();
	            return;
	        }
	    }
        request.getRequestDispatcher("xacNhanDonHang.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
