package Model.sach;

import java.util.ArrayList;

public class sachbo {
	sachdao sdao = new sachdao();
	ArrayList<sach> ds;
	public ArrayList<sach> getTimsach(String pagerow, String keyLoai, String keyTen) throws Exception{
		ds= sdao.getTimsach(pagerow,keyLoai,keyTen);
		return ds;
	}
	
	public sach TimMaSach(String maSach) throws Exception {
	    if (ds == null) {
	        ds = sdao.getAllSach("",""); // nạp danh sách sách nếu chưa có
	    }
	    for (sach s : ds)
	        if (s.getMasach().trim().equalsIgnoreCase(maSach.trim())) 
	            return s;
	    return null;
	}
	public ArrayList<sach> AllSach(String keyLoai, String keyTen) throws Exception {
		ds = sdao.getAllSach(keyLoai,keyTen);
	    System.out.printf("=====>ds"+ ds);
	    return ds;
	}
	public int addSach(String masach, String tensach, String tacgia,
			   long soluong, long gia, String anh, String maloai) throws Exception {
		return sdao.addSach(masach, tensach, tacgia, soluong, gia, anh, maloai);
}

public int updateSach(String masach, String tensach, String tacgia,
				  long soluong, long gia, String anh, String maloai) throws Exception {
	return sdao.updateSach(masach, tensach, tacgia, soluong, gia, anh, maloai);
}

public int deleteSach(String masach) throws Exception {
	return sdao.deleteSach(masach);
}

public sach getSachByMa(String masach) throws Exception {
    return sdao.getSachByMa(masach);
}

}

	
	// tìm kiếm theo phân trang

	
//	public ArrayList<sach> TimMa(String maloai) throws Exception{
//		if (ds == null) ds = sdao.getsach();
//		ArrayList<sach> tam= new ArrayList<sach>();
//		for(sach s:ds)
//			if(s.getMaloai().trim().toLowerCase().equals(maloai.trim().toLowerCase()))
//				tam.add(s);
//		return tam;
//		
//	}
//	public ArrayList<sach> Tim(String key) throws Exception{
//		if (ds == null) ds = sdao.getsach();
//		ArrayList<sach> tam= new ArrayList<sach>();
//		for(sach s:ds)
//			if(s.getTensach().trim().toLowerCase().contains(key.trim().toLowerCase())
//				||s.getTacgia().trim().toLowerCase().contains(key.trim().toLowerCase())
//				)
//				tam.add(s);
//		return tam;
//	}
	