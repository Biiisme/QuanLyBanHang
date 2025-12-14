package Model.Loai;

public class loai {
    private String maloai;
    private String tenloai;
    // Phatsinh hai hàm tạo
    // all các hàm get set
    
	public String getMaloai() {
		return maloai;
	}
	public loai() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public loai(String maloai, String tenloai) {
		super();
		this.maloai = maloai;
		this.tenloai = tenloai;
	}
	public void setMaloai(String maloai) {
		this.maloai = maloai;
	}
	public String getTenloai() {
		return tenloai;
	}
	public void setTenloai(String tenloai) {
		this.tenloai = tenloai;
	}
}
