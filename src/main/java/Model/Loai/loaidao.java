package Model.Loai;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Model.KetNoi.KetNoi;

public class loaidao {
	public ArrayList<loai> getloai() throws Exception{
	    ArrayList<loai> ds= new ArrayList<loai>();
	    //b1: Kết nối vao csdl
	      KetNoi kn= new KetNoi();
	      kn.ketnoi();
	    //b2: Thiet lap cau lenh sql
	      String sql= "select * from loai";
	      PreparedStatement cmd= kn.cn.prepareStatement(sql);
	    //b3: Truyen tham so vao cau lẹnh sql (neu co)
	      //b4: Cho thuc hien cau lenh sql
	      ResultSet rs= cmd.executeQuery();
	    //b5: Duyet rs va luu vao mang dong
	      while(rs.next()) {
	    	  String maloai =rs.getString("maloai");
	    	  String tenloai=rs.getString("tenloai");
	    	  ds.add(new loai(maloai, tenloai));
	      }
	    //b6: Dong  cac doi tuong dang mo: rs, ket noi
	      rs.close();kn.cn.close();
	    return ds;
	}
	// Thêm loại
	public int addLoai(String maloai, String tenloai) throws Exception{
	    KetNoi kn=new KetNoi();
	    kn.ketnoi();
	    String sql="INSERT INTO Loai VALUES (?,?)";
	    PreparedStatement cmd=kn.cn.prepareStatement(sql);
	    cmd.setString(1, maloai);
	    cmd.setString(2, tenloai);
	    int kq = cmd.executeUpdate();
	    kn.cn.close();
	    return kq;
	}

	// Sửa loại
	public int updateLoai(String maloai, String tenloai) throws Exception{
	    KetNoi kn=new KetNoi();
	    kn.ketnoi();
	    String sql="UPDATE Loai SET tenloai=? WHERE maloai=?";
	    PreparedStatement cmd=kn.cn.prepareStatement(sql);
	    cmd.setString(1, tenloai);
	    cmd.setString(2, maloai);
	    int kq = cmd.executeUpdate();
	    kn.cn.close();
	    return kq;
	}

	// Xóa loại
	public int deleteLoai(String maloai) throws Exception{
	    KetNoi kn=new KetNoi();
	    kn.ketnoi();
	    String sql="DELETE FROM Loai WHERE maloai=?";
	    PreparedStatement cmd= kn.cn.prepareStatement(sql);
	    cmd.setString(1, maloai);
	    int kq = cmd.executeUpdate();
	    kn.cn.close();
	    return kq;
	}
	// Tìm kiếm loại theo tên hoặc mã
	public ArrayList<loai> searchLoai(String key) throws Exception {
	    ArrayList<loai> ds = new ArrayList<loai>();

	    KetNoi kn = new KetNoi();
	    kn.ketnoi();

	    String sql = "SELECT * FROM Loai WHERE TenLoai LIKE ? OR MaLoai LIKE ?";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);

	    cmd.setString(1, "%" + key + "%");
	    cmd.setString(2, "%" + key + "%");

	    ResultSet rs = cmd.executeQuery();

	    while (rs.next()) {
	        String maloai = rs.getString("maloai");
	        String tenloai = rs.getString("tenloai");
	        ds.add(new loai(maloai, tenloai));
	    }

	    rs.close();
	    kn.cn.close();
	    return ds;
	}

}
