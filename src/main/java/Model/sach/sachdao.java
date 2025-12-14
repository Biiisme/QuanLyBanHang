package Model.sach;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Model.KetNoi.KetNoi;

public class sachdao {
	public ArrayList<sach> getTimsach(String pagerow, String keyLoai , String keyTen) throws Exception{
		ArrayList<sach> ds= new ArrayList<sach> ();
		//b1: Kết nối vao csdl
	      KetNoi kn= new KetNoi();
	      kn.ketnoi();
	    //b2: Thiet lap cau lenh sql
	      System.out.printf("====>2"+keyTen);
	  String sql = "SELECT *FROM Sach WHERE TenSach LIKE ? and ( ?= '' OR MaLoai = ?) ORDER BY NgayNhap DESC,MaSach "
	     		+ "OFFSET ? ROWS FETCH NEXT 6 ROWS ONLY";

	      
	      PreparedStatement cmd= kn.cn.prepareStatement(sql);
	    //b3: Truyen tham so vao cau lẹnh sql (neu co)
	      cmd.setString(1, "%" + keyTen + "%");
	      cmd.setString(2,keyLoai );
	      cmd.setString(3, keyLoai);
	      
	      int offset = Integer.parseInt(pagerow) *6 - 6;
	      cmd.setInt(4, offset);
	      //b4: Cho thuc hien cau lenh sql
	      ResultSet rs= cmd.executeQuery();
	    //b5: Duyet rs va luu vao mang dong
	      while(rs.next()) {
	    	 String masach = rs.getString("masach");
	    	 String tensach =rs.getString("tensach");
	    	  String tacgia=rs.getString("tacgia");
	    	  Long soluong = rs.getLong("soluong");
	    	  Long gia = rs.getLong("gia");
	    	  String anh =rs.getString("anh");
	    	  String maloai=rs.getString("maloai");
	    	  ds.add(new sach( masach,tensach, tacgia,soluong,gia,anh,maloai));
	      }
	    //b6: Dong  cac doi tuong dang mo: rs, ket noi
	      rs.close();kn.cn.close();
	      System.out.printf("====>3"+ds);
		return ds;
		
	}

//tim kiem theo ma sach
public ArrayList<sach> getAllSach( String keyLoai , String keyTen) throws Exception{
	ArrayList<sach> ds= new ArrayList<sach> ();
	//b1: Kết nối vao csdl
      KetNoi kn= new KetNoi();
      kn.ketnoi();
    //b2: Thiet lap cau lenh sql
      
  String sql = "SELECT *FROM Sach WHERE TenSach LIKE ? and ( ?= '' OR MaLoai = ?) ";

      
      PreparedStatement cmd= kn.cn.prepareStatement(sql);
      cmd.setString(1, "%" + keyTen + "%");
      cmd.setString(2,keyLoai );
      cmd.setString(3, keyLoai);
      //b4: Cho thuc hien cau lenh sql
      ResultSet rs= cmd.executeQuery();
    //b5: Duyet rs va luu vao mang dong
      while(rs.next()) {
    	 String masach = rs.getString("masach");
    	 String tensach =rs.getString("tensach");
    	  String tacgia=rs.getString("tacgia");
    	  Long soluong = rs.getLong("soluong");
    	  Long gia = rs.getLong("gia");
    	  String anh =rs.getString("anh");
    	  String maloai=rs.getString("maloai");
    	  ds.add(new sach( masach,tensach, tacgia,soluong,gia,anh,maloai));
      }
    //b6: Dong  cac doi tuong dang mo: rs, ket noi
      rs.close();kn.cn.close();
	return ds;
	
}
//Thêm sách
public int addSach(String masach, String tensach, String tacgia, long soluong,
                long gia,String anh, String maloai) throws Exception {
 KetNoi kn = new KetNoi();
 kn.ketnoi();
 String sql = "INSERT INTO Sach(masach, tensach, soluong, gia, maloai, sotap, anh, ngaynhap, tacgia) VALUES (?, ?, ?, ?, ?, 1, ?, GETDATE(), ?)";
 PreparedStatement cmd = kn.cn.prepareStatement(sql);
 cmd.setString(1, masach);
 cmd.setString(2, tensach);
 cmd.setLong(3, soluong);
 cmd.setLong(4, gia);
 cmd.setString(5, maloai);
// cmd.setString(6, sotap);
 cmd.setString(6, anh);
 cmd.setString(7, tacgia);

 int kq = cmd.executeUpdate();
 kn.cn.close();
 return kq;
}

//Sửa sách
public int updateSach(String masach, String tensach, String tacgia, long soluong,
                   long gia, String anh, String maloai) throws Exception {
 KetNoi kn = new KetNoi();
 kn.ketnoi();
 String sql = "UPDATE Sach SET tensach=?, tacgia=?, soluong=?, gia=?, anh=?, maloai=? WHERE masach=?";
 PreparedStatement cmd = kn.cn.prepareStatement(sql);
 cmd.setString(1, tensach);
 cmd.setString(2, tacgia);
 cmd.setLong(3, soluong);
 cmd.setLong(4, gia);
 cmd.setString(5, anh);
 cmd.setString(6, maloai);
 cmd.setString(7, masach);
 int kq = cmd.executeUpdate();
 kn.cn.close();
 return kq;
}

//Xóa sách
public int deleteSach(String masach) throws Exception {
 KetNoi kn = new KetNoi();
 kn.ketnoi();
 String sql = "DELETE FROM Sach WHERE masach=?";
 PreparedStatement cmd = kn.cn.prepareStatement(sql);
 cmd.setString(1, masach);
 int kq = cmd.executeUpdate();
 kn.cn.close();
 return kq;
}
public sach getSachByMa(String masach) throws Exception {
    sach s = null;

    KetNoi kn = new KetNoi();
    kn.ketnoi();
    System.out.printf("masach %s",masach);
    String sql = "SELECT * FROM Sach WHERE masach = ?";
    PreparedStatement cmd = kn.cn.prepareStatement(sql);
    cmd.setString(1, masach);

    ResultSet rs = cmd.executeQuery();
    if (rs.next()) {
    	System.out.println("run======");
        s = new sach(
            rs.getString("masach"),
            rs.getString("tensach"),
            rs.getString("tacgia"),
            rs.getLong("soluong"),
            rs.getLong("gia"),
            rs.getString("anh"),
            rs.getString("maloai")
        );
    }

    rs.close();
    kn.cn.close();
    return s;
}

}
