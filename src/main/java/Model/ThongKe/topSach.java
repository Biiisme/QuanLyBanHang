package Model.ThongKe;

public class topSach {
	private String tenSach;
	private int soLuongBan;
	public String getTenSach() {
		return tenSach;
	}
	public void setTenSach(String tenSach) {
		this.tenSach = tenSach;
	}
	public int getSoLuongBan() {
		return soLuongBan;
	}
	public void setSoLuongBan(int soLuongBan) {
		this.soLuongBan = soLuongBan;
	}
	public topSach(String tenSach, int soLuongBan) {
		super();
		this.tenSach = tenSach;
		this.soLuongBan = soLuongBan;
	}
	public topSach() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
