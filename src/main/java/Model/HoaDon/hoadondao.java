package Model.HoaDon;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Model.KetNoi.KetNoi;
import Model.lichsu.lichsu;
import Model.sach.sach;

public class hoadondao {
	KetNoi kn = new KetNoi();
	public int Them(long makh) throws Exception {

		String query = "insert into hoadon(makh,NgayMua,damua)values(?,GETDATE(),0)";

		KetNoi kn = new KetNoi();

		kn.ketnoi();
		Connection conn = kn.cn;

		PreparedStatement ps = conn.prepareStatement(query);
		ps.setLong(1, makh);

		int kq = ps.executeUpdate();

		ps.close();

		conn.close();
		return kq;
	}

	public long GetmaxHd() throws Exception {
		KetNoi kn = new KetNoi();
		kn.ketnoi();
		Connection conn = kn.cn;
		// lấy mã hóa đơn lớn nhất
		String query = "select max(MaHoaDon)as MaxHd from hoadon";
		PreparedStatement ps = conn.prepareStatement(query);

		ResultSet rs = ps.executeQuery();
		long max = 0;
		if (rs.next())
			max = rs.getLong("MaxHd");

		ps.close();
		rs.close();
		return max;
	}
	
	public ArrayList<hoadon> getLisHoaDon() throws Exception {
        ArrayList<hoadon> ds = new ArrayList<hoadon>();

        kn.ketnoi();

        // Câu truy vấn JOIN 3 bảng: hoadon, chitiet, sach
        String sql = "select hoadon.MaHoaDon,hoadon.makh,hoten,NgayMua,hoadon.damua,diachi,sum(SoLuongMua*gia) as thanhTien from hoadon\r\n"
        		+ "inner join KhachHang on KhachHang.makh = hoadon.makh\r\n"
        		+ "inner join ChiTietHoaDon c on c.MaHoaDon = hoadon.MaHoaDon\r\n"
        		+ "inner join sach on sach.masach = c.MaSach\r\n"
        		+ "group by  hoadon.MaHoaDon,hoadon.makh,hoten,NgayMua,hoadon.damua,diachi\r\n"
        		+ "order by NgayMua desc";

        PreparedStatement cmd = kn.cn.prepareStatement(sql);

        ResultSet rs = cmd.executeQuery();

        // Duyệt từng dòng kết quả
        while (rs.next()) {
            int maHoaDon = rs.getInt("MaHoaDon");
            int maKH = rs.getInt("makh");
            String tenKH = rs.getString("hoten");
            Date ngayMua = rs.getDate("NgayMua");
            int daMua = rs.getInt("damua");
            String diaChi= rs.getString("diachi");
            Double thanhTien = rs.getDouble("thanhTien");
            		
            ds.add(new hoadon(maHoaDon, maKH, tenKH, thanhTien,ngayMua, daMua, diaChi));
        }

        rs.close();
        kn.cn.close();
        return ds;
    }

	public int xacNhanHoaDon(int maHoaDon) throws Exception {
	    kn.ketnoi();
	    String sql = "UPDATE HoaDon SET damua=1 WHERE MaHoaDon=?";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);
	    cmd.setInt(1, maHoaDon);

	    int kq = cmd.executeUpdate(); 

	    cmd.close();
	    kn.cn.close();               
	    return kq;
	}
}
