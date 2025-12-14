package controller;

import java.awt.Desktop.Action;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import Model.*;
import Model.HoaDon.ChiTietHoaDonDAO;
import Model.HoaDon.hoadondao;
import Model.KhachHang.khachhang;
import Model.Loai.loaibo;
import Model.giohang.giohang;
import Model.giohang.giohangbo;
import Model.sach.sach;
import Model.sach.sachbo;

@WebServlet("/giohangController")
public class giohangController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public giohangController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
        String target = request.getParameter("target");
        String ms = request.getParameter("masach");
        sachbo sbo = new sachbo();

        HttpSession session = request.getSession();
        
        giohangbo ghBo = (giohangbo) session.getAttribute("gio");
        if (ghBo == null) {
            ghBo = new giohangbo();
            session.setAttribute("gio", ghBo);
        }
        if ("xoahet".equals(target)) {
            ghBo.XoaHet();
            response.sendRedirect("giohangController");
            return;
        }

        if ("capnhat".equals(target)) {
            // duyệt tất cả tham số có dạng soluong_masach
            for (String key : request.getParameterMap().keySet()) {
                if (key.startsWith("soluong_")) {
                	System.out.printf("key",key);
                    String masach = key.substring(8);
                    String slStr = request.getParameter(key);
                    try {
                        long sl = Long.parseLong(slStr);
                        ghBo.su(masach, sl);
                    } catch (Exception e) { e.printStackTrace(); }
                }
            }
            response.sendRedirect("giohangController");
            return;
        }


        if (target != null) {
        	if ("them".equals(target)) {
        	    try {
        	        sach s = sbo.TimMaSach(ms);

        	        ghBo.them(s);
        	        // Sau khi thêm xong, chuyển sang trang giỏ hàng
        	        response.sendRedirect("giohangController");
        	        return;
        	    } catch (Exception e) {
        	        e.printStackTrace();
        	    }
        	}

            if (("xoa".equals(target))) {
                String masachxoa = request.getParameter("masach");
                ghBo.xoasp(masachxoa);
                response.sendRedirect("giohangController");
                return;    
            }
            
                   
        }
        khachhang kh = (khachhang) session.getAttribute("un");
        String action = request.getParameter("action");
        if("xacnhan".equals(action))  {
        	//ktra đăng nhập
        	
        	if(kh == null) {
        		response.sendRedirect("dangnhap.jsp");
        		
        		return;
        	}
        } 
        // lây giohang 
        giohangbo gh = (giohangbo) session.getAttribute("gio");
        if( gh == null || gh.getDs().isEmpty()) {
        	response.sendRedirect("giohang.jsp");
            return;   
        }
        
        //luucsdl
        try {
            hoadondao hdDao = new hoadondao();
            ChiTietHoaDonDAO cthdDao = new ChiTietHoaDonDAO();
            hdDao.Them(kh.getMakh());
            long maHoaDon = hdDao.GetmaxHd();

            for (giohang item : gh.getDs()) {
                cthdDao.ThemCTHD( item.getMasach(), (long)item.getSoluong(),(long)maHoaDon);
            }
            // Xoá giỏ hàng sau khi đặt
            session.removeAttribute("gio");

            // Chuyển đến trang lịch sử mua hàng
          //  response.sendRedirect("lichsumuahang.jsp");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        loaibo lbo = new loaibo();
        try {
            request.setAttribute("dsloai", lbo.getloai());
        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("dsSachGioHang", ghBo.getDs());
        request.getRequestDispatcher("giohang.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
