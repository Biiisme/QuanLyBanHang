package Model.ThongKe;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Model.KetNoi.KetNoi;

public class thongkeDao {
	public double tongSach() throws Exception {
		double tong =0;
	    KetNoi kn = new KetNoi();
	    kn.ketnoi();

	    String sql = "SELECT count(*) FROM Sach";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);

	    ResultSet rs = cmd.executeQuery();
	    if (rs.next()) {
	        tong = rs.getDouble(1);
	    }

	    rs.close();
	    kn.cn.close();
	    return tong;
	}
	
	public double soSachDaBan() throws Exception {
		double soSachDaBan =0;
	    KetNoi kn = new KetNoi();
	    kn.ketnoi();

	    String sql = "SELECT SUM(SoLuongMua) AS SachDaBan FROM ChiTietHoaDon WHERE damua = 1;";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);

	    ResultSet rs = cmd.executeQuery();
	   
	    if (rs.next()) {
	    	soSachDaBan = rs.getDouble(1);
	    }
	    rs.close();
	    kn.cn.close();
	    return soSachDaBan;
	}
	
	public double soLoai() throws Exception {
		double soLoai =0;
	    KetNoi kn = new KetNoi();
	    kn.ketnoi();

	    String sql = "SELECT count(*) from loai";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);

	    ResultSet rs = cmd.executeQuery();
	    if (rs.next()) {
	    	soLoai = rs.getDouble(1);
	    }
	    rs.close();
	    kn.cn.close();
	    return soLoai;
	}
	
	public double doanhThu() throws Exception {
		double doanhThu =0;
	    KetNoi kn = new KetNoi();
	    kn.ketnoi();

	    String sql = "SELECT SUM(ct.SoLuongMua * s.gia) AS DoanhThu\r\n"
	    		+ "FROM hoadon hd\r\n"
	    		+ "inner join ChiTietHoaDon ct on ct.MaHoaDon = hd.MaHoaDon\r\n"
	    		+ "JOIN sach s ON ct.MaSach = s.masach\r\n"
	    		+ "WHERE hd.damua = 1";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);

	    ResultSet rs = cmd.executeQuery();
	    if (rs.next()) {
	    doanhThu = rs.getDouble(1);
	    }
	    rs.close();
	    kn.cn.close();
	    return doanhThu;
	}
	
	public ArrayList<sachLoai> soSachTheoLoai() throws Exception {
		ArrayList<sachLoai> ds = new ArrayList<sachLoai>();
	    KetNoi kn = new KetNoi();
	    kn.ketnoi();

	    String sql = "SELECT l.tenloai, COUNT(s.masach) AS SoSach\r\n"
	    		+ "FROM loai l\r\n"
	    		+ "LEFT JOIN sach s ON l.maloai = s.maloai\r\n"
	    		+ "GROUP BY l.tenloai;";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);

	    ResultSet rs = cmd.executeQuery();
	    while(rs.next()) {
	    	String tenLoai = rs.getString("tenloai");
	    	int soSach =  rs.getInt("SoSach");
	    	ds.add(new sachLoai(tenLoai, soSach)); 
	    }

	    rs.close();
	    kn.cn.close();
	    return ds;
	}
	
	public ArrayList<topSach> topSach() throws Exception {
		ArrayList<topSach> ds = new ArrayList<topSach>();
	    KetNoi kn = new KetNoi();
	    kn.ketnoi();

	    String sql = "SELECT TOP 5 \r\n"
	    		+ "    s.tensach,\r\n"
	    		+ "    SUM(ct.SoLuongMua) AS TongBan\r\n"
	    		+ "FROM ChiTietHoaDon ct\r\n"
	    		+ "JOIN sach s ON ct.MaSach = s.masach\r\n"
	    		+ "WHERE ct.damua = 1\r\n"
	    		+ "GROUP BY s.tensach\r\n"
	    		+ "ORDER BY TongBan DESC;";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);

	    ResultSet rs = cmd.executeQuery();
	    while(rs.next()) {
	    	String tenLoai = rs.getString("tensach");
	    	int soSach =  rs.getInt("TongBan");
	    	ds.add(new topSach(tenLoai, soSach)); 
	    }

	    rs.close();
	    kn.cn.close();
	    return ds;
	}
}
