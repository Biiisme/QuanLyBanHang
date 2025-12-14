package Model.KhachHang;

import java.sql.PreparedStatement;
import java.sql.ResultSet;


import Model.KetNoi.KetNoi;

public class khachhangdao {
	public khachhang ktDangNhap(String tendn, String pass) throws Exception{
   	 //b1: Kết nối vao csdl
	      KetNoi kn= new KetNoi();
	      kn.ketnoi();
	    //b2: Thiet lap cau lenh sql
	      String sql= "select * from khachhang where tendn=? and pass=?";
	      PreparedStatement cmd= kn.cn.prepareStatement(sql);
	    //b3: Truyen tham so vao cau lẹnh sql (neu co)
	      cmd.setString(1, tendn);
	      cmd.setString(2,pass);
	      //b4: Cho thuc hien cau lenh sql
	      ResultSet rs= cmd.executeQuery();
	    //b5: Duyet rs va luu vao mang dong
	      khachhang kh= null;
	      if(rs.next()) {//Neu dang nhap thanh cong
	    	 kh = new khachhang(
	    	 rs.getLong("makh"),
	    	 rs.getString("hoten"),
	    	  rs.getString("diachi"),
	    	  rs.getString("sodt"),
	    	  rs.getString("email"),
	    	  rs.getString("tendn"),
	    	  rs.getString("pass")
	    	);
	    	  
	      }
	    //b6: Dong  cac doi tuong dang mo: rs, ket noi
	      rs.close();kn.cn.close();
	      return kh;
   }
public boolean KtraTaiKhoan(String tendn) throws  Exception {
		
		//b1: Kết nối vao csdl
	      KetNoi kn= new KetNoi();
	      kn.ketnoi();
	    //b2: Thiet lap cau lenh sql
	      String sql= "select * from khachhang where tendn=?";
	      PreparedStatement cmd= kn.cn.prepareStatement(sql);
	    //b3: Truyen tham so vao cau lẹnh sql (neu co)
	      cmd.setString(1, tendn);
	      
	      //b4: Cho thuc hien cau lenh sql
	      ResultSet rs= cmd.executeQuery();
	      boolean exists = rs.next();
	    //b6: Dong  cac doi tuong dang mo: rs, ket noi
	      rs.close();kn.cn.close();
	      return exists;
	}
	// thêm mới
	public int ThemKH (khachhang c) throws Exception {
		//b1: Kết nối vao csdl
	      KetNoi kn= new KetNoi();
	      kn.ketnoi();
	    //b2: Thiet lap cau lenh sql
	      String sql=" insert into KhachHang (hoten, diachi, sodt, email, tendn, pass) values (?, ?, ?, ?, ?, ?)";
	      PreparedStatement cmd= kn.cn.prepareStatement(sql);
	      cmd.setString(1, c.getHoten());
	      cmd.setString(2, c.getDiachi());
	      cmd.setString(3, c.getSodt());
	      cmd.setString(4, c.getEmail());
	      cmd.setString(5, c.getTendn());
	      cmd.setString(6, c.getPass());
	      
	      int result = cmd.executeUpdate();
	      kn.cn.close();
	      return result;
	}
	
}
