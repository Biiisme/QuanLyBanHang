package Model.KhachHang;



public class khachhangbo {
	khachhangdao khdao= new khachhangdao();
	   public khachhang ktDangNhap(String tendn, String pass) throws Exception{
		   return khdao.ktDangNhap(tendn, pass);
	   }
	  
	   public String DangKi(khachhang c) throws Exception {
		   if( khdao.KtraTaiKhoan(c.getTendn())) {
			   return("Ten dang nhap da ton tai");
			   					   
		   }
		   khdao.ThemKH(c);
		   return "OK";
		
	}
}
