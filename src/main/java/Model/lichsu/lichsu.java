package Model.lichsu;

import java.sql.Date;

public class lichsu {
	private long maHoaDon;
    private String tenSach;
    private int soLuong;
    private long gia;
    private Date ngayMua;
    private int damua;
	public long getMaHoaDon() {
		return maHoaDon;
	}
	public void setMaHoaDon(long maHoaDon) {
		this.maHoaDon = maHoaDon;
	}
	public String getTenSach() {
		return tenSach;
	}
	public void setTenSach(String tenSach) {
		this.tenSach = tenSach;
	}
	public int getSoLuong() {
		return soLuong;
	}
	public void setSoLuong(int soLuong) {
		this.soLuong = soLuong;
	}
	public long getGia() {
		return gia;
	}
	public void setGia(long gia) {
		this.gia = gia;
	}
	public Date getNgayMua() {
		return ngayMua;
	}
	public void setNgayMua(Date ngayMua) {
		this.ngayMua = ngayMua;
	}
	public int getDamua() {
		return damua;
	}
	public void setDamua(int damua) {
		this.damua = damua;
	}
	@Override
	public String toString() {
		return "lichsu [maHoaDon=" + maHoaDon + ", tenSach=" + tenSach + ", soLuong=" + soLuong + ", gia=" + gia
				+ ", ngayMua=" + ngayMua + ", damua=" + damua + "]";
	}
	public lichsu(long maHoaDon, String tenSach, int soLuong, long gia, Date ngayMua, int damua) {
		super();
		this.maHoaDon = maHoaDon;
		this.tenSach = tenSach;
		this.soLuong = soLuong;
		this.gia = gia;
		this.ngayMua = ngayMua;
		this.damua = damua;
	}
	
}