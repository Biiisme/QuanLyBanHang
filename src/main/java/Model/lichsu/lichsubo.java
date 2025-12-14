package Model.lichsu;

import java.util.ArrayList;

public class lichsubo {
	lichsudao lsdao= new lichsudao();
	public ArrayList<lichsu> getlichsu(Long makh) throws Exception{
	    return lsdao.getLichSu(makh);
	}
	public int updateTrangThai(long maCTHD) throws Exception {
		return lsdao.updateTrangThai(maCTHD);
	}
	public ArrayList<lichsu> getlichsuHd(int mahd) throws Exception{
	    return lsdao.getLichSuHD(mahd);
	}
}
