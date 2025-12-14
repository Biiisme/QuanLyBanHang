package Model.ThongKe;

public class sachLoai {
	private String tenLoai;
	private int soSach;
	public String getTenLoai() {
		return tenLoai;
	}
	public void setTenLoai(String tenLoai) {
		this.tenLoai = tenLoai;
	}
	public int getSoSach() {
		return soSach;
	}
	public void setSoSach(int soSach) {
		this.soSach = soSach;
	}
	public sachLoai(String tenLoai, int soSach) {
		super();
		this.tenLoai = tenLoai;
		this.soSach = soSach;
	}
	public sachLoai() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
