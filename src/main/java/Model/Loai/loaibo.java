package Model.Loai;

import java.util.ArrayList;

public class loaibo {
	loaidao ldao= new loaidao();
	public ArrayList<loai> getloai() throws Exception{
			return ldao.getloai();
	}
	public int addLoai(String maloai, String tenloai) throws Exception{
		return ldao.addLoai(maloai, tenloai);
	}

	public int updateLoai(String maloai, String tenloai) throws Exception{
		return ldao.updateLoai(maloai, tenloai);
	}

	public int deleteLoai(String maloai) throws Exception{
		return ldao.deleteLoai(maloai);
	}
	public ArrayList<loai> searchLoai(String key) throws Exception {
	    return ldao.searchLoai(key);
	}

}
