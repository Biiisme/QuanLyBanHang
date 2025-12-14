package Model.HoaDon;

import java.sql.Date;

public class hoadon {
	private int maHoaDon;
	private int maKhachHang;
	private String tenKhachHang;
	private double tongTien;
	private Date ngayMua;
	private int daMua;
	private String diaChi;
	
	public int getDaMua() {
		return daMua;
	}
	public void setDaMua(int daMua) {
		this.daMua = daMua;
	}
	public String getDiaChi() {
		return diaChi;
	}
	public void setDiaChi(String diaChi) {
		this.diaChi = diaChi;
	}
	public int getMaHoaDon() {
		return maHoaDon;
	}
	public void setMaHoaDon(int maHoaDon) {
		this.maHoaDon = maHoaDon;
	}
	public int getMaKhachHang() {
		return maKhachHang;
	}
	public void setMaKhachHang(int maKhachHang) {
		this.maKhachHang = maKhachHang;
	}
	public String getTenKhachHang() {
		return tenKhachHang;
	}
	public void setTenKhachHang(String tenKhachHang) {
		this.tenKhachHang = tenKhachHang;
	}
	public double getTongTien() {
		return tongTien;
	}
	public void setTongTien(double tongTien) {
		this.tongTien = tongTien;
	}
	public Date getNgayMua() {
		return ngayMua;
	}
	public void setNgayMua(Date ngayMua) {
		this.ngayMua = ngayMua;
	}
	
	public hoadon(int maHoaDon, int maKhachHang, String tenKhachHang, double tongTien, Date ngayMua, int daMua,
			String diaChi) {
		super();
		this.maHoaDon = maHoaDon;
		this.maKhachHang = maKhachHang;
		this.tenKhachHang = tenKhachHang;
		this.tongTien = tongTien;
		this.ngayMua = ngayMua;
		this.daMua = daMua;
		this.diaChi = diaChi;
	}
	public hoadon() {
		super();
		// TODO Auto-generated constructor stub
	}
}
