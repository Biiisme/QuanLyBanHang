package Model.ThongKe;

import java.util.ArrayList;

public class thongkeBO {
	thongkeDao tkDao =  new thongkeDao();
	public thongke getThongKe() throws Exception {
		thongke tk =new thongke(tkDao.tongSach() ,tkDao.soSachDaBan(),tkDao.doanhThu(),tkDao.soLoai());
	
		return tk;
	}
	
	public ArrayList<sachLoai> getSachLoai() throws Exception {
		return tkDao.soSachTheoLoai();
	}
	
	public ArrayList<topSach> getTopSach() throws Exception {
		return tkDao.topSach();
	}
}
