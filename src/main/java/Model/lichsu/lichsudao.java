package Model.lichsu;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Model.KetNoi.KetNoi;

public class lichsudao {
	KetNoi kn = new KetNoi();
	
	public int updateTrangThai(long maCTHD) throws Exception {

		String query = " UPDATE ChiTietHoaDon SET damua = 1 WHERE MaChiTietHD = ?";
		kn.ketnoi();
		Connection conn = kn.cn;

		PreparedStatement ps = conn.prepareStatement(query);
		ps.setLong(1, maCTHD);

		int kq = ps.executeUpdate();

		ps.close();

		conn.close();
		return kq;
	}

    public ArrayList<lichsu> getLichSu(long makh) throws Exception {
        ArrayList<lichsu> ds = new ArrayList<>();

        kn.ketnoi();

        // Câu truy vấn JOIN 3 bảng: hoadon, chitiet, sach
        String sql = "SELECT cthd.MaChiTietHD, s.tensach, cthd.SoLuongMua, s.gia, hd.NgayMua, cthd.damua " +
                     "FROM hoadon hd " +
                     "JOIN ChiTietHoaDon cthd ON hd.MaHoaDon = cthd.MaHoaDon " +
                     "JOIN sach s ON s.masach = cthd.MaSach " +
                     "WHERE hd.makh = ? " +
                     "ORDER BY hd.NgayMua DESC";

        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setLong(1, makh);
        ResultSet rs = cmd.executeQuery();

        // Duyệt từng dòng kết quả
        while (rs.next()) {
            long maHoaDon = rs.getLong("MaChiTietHD");
            String tenSach = rs.getString("tensach");
            int soLuong = rs.getInt("SoLuongMua");
            long gia = rs.getLong("gia");
            Date ngayMua = rs.getDate("NgayMua");
            int damua= rs.getInt("damua");
            		

            ds.add(new lichsu(maHoaDon, tenSach, soLuong, gia, ngayMua, damua));
        }

        rs.close();
        kn.cn.close();
        return ds;
    }
    
    public ArrayList<lichsu> getLichSuHD(int maHoaDon) throws Exception {
        ArrayList<lichsu> ds = new ArrayList<>();

        kn.ketnoi();

        // Câu truy vấn JOIN 3 bảng: hoadon, chitiet, sach
        String sql = "SELECT cthd.MaChiTietHD, s.tensach, cthd.SoLuongMua, s.gia, hd.NgayMua, cthd.damua " +
                     "FROM hoadon hd " +
                     "JOIN ChiTietHoaDon cthd ON hd.MaHoaDon = cthd.MaHoaDon " +
                     "JOIN sach s ON s.masach = cthd.MaSach " +
                     "WHERE hd.MaHoaDon = ? " +
                     "ORDER BY hd.NgayMua DESC";

        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setInt(1, maHoaDon);
        ResultSet rs = cmd.executeQuery();

        // Duyệt từng dòng kết quả
        while (rs.next()) {
            long mahd = rs.getLong("MaChiTietHD");
            String tenSach = rs.getString("tensach");
            int soLuong = rs.getInt("SoLuongMua");
            long gia = rs.getLong("gia");
            Date ngayMua = rs.getDate("NgayMua");
            int damua= rs.getInt("damua");
            		

            ds.add(new lichsu(mahd, tenSach, soLuong, gia, ngayMua, damua));
        }

        rs.close();
        kn.cn.close();
        return ds;
    }

}
