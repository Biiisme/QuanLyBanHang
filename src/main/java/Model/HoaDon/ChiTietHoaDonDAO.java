package Model.HoaDon;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Model.KetNoi.KetNoi;

public class ChiTietHoaDonDAO {
public int ThemCTHD(String masach ,long SLmua,long mahd) throws Exception{
		
	 	String query = "insert into ChiTietHoaDon(MaSach,SoLuongMua,MaHoaDon)values(?,?,?);";

	    KetNoi kn = new KetNoi();
	    
	        kn.ketnoi();  // Kết nối đến cơ sở dữ liệu
	        Connection conn = kn.cn;

	        PreparedStatement ps = conn.prepareStatement(query);
	        ps.setString(1, masach);
	        ps.setLong(2, SLmua);
	        ps.setLong(3, mahd);
	        
	        int kq = ps.executeUpdate();
	      
	        ps.close();
	      
	        conn.close();  // Đóng kết nối
	   return kq;
	}
}
