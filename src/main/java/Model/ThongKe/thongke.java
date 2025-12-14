package Model.ThongKe;

public class thongke {
	private double tongSach;
	private double soSachDaBan;
	private double doanhThu;
	private double tongLoai;
	public double getTongSach() {
		return tongSach;
	}
	public void setTongSach(double tongSach) {
		this.tongSach = tongSach;
	}
	public double getSoSachDaBan() {
		return soSachDaBan;
	}
	public void setSoSachDaBan(double soSachDaBan) {
		this.soSachDaBan = soSachDaBan;
	}
	public double getDoanhThu() {
		return doanhThu;
	}
	public void setDoanhThu(double doanhThu) {
		this.doanhThu = doanhThu;
	}
	public double getTongLoai() {
		return tongLoai;
	}
	public void setTongLoai(double tongLoai) {
		this.tongLoai = tongLoai;
	}
	public thongke(double tongSach, double soSachDaBan, double doanhThu, double tongLoai) {
		super();
		this.tongSach = tongSach;
		this.soSachDaBan = soSachDaBan;
		this.doanhThu = doanhThu;
		this.tongLoai = tongLoai;
	}
	public thongke() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
