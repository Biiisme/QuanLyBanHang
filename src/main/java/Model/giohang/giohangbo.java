package Model.giohang;

import java.util.ArrayList;

import Model.sach.sach;

public class giohangbo {
         private ArrayList<giohang> ds= new ArrayList<>();
         public ArrayList<giohang> getDs() {
			return ds;
			}
      // them
    public void them(sach newSach) {
    	for (giohang g : ds) {
    		if(g.getMasach().equals(newSach.getMasach())) {
    			// có rồi thì cộng số lượng thêm
    			g.setSoluong(g.getSoluong()+ 1);
    			
    			return;
    		}
    	}
    	// nếu chưa có thì thêm mới
    	
    	ds.add(new giohang(newSach.getMasach(), newSach.getTensach(),1, newSach.getGia(), newSach.getAnh()));
    	return;
    }
    // sửa sl
    public void su(String masach, long soluong) {
    	for ( giohang g: ds) {
    		if(g.getMasach().equals(masach)) {
    			g.setSoluong(soluong);
    			return;
    		}
    	}
    }
    // xóa một sp trong giỏi hàng
    public void xoasp(String masach) {
    	for ( int i=0; i < ds.size(); i++) {
    			if(ds.get(i).getMasach().equals(masach)) {
    				ds.remove(i);// xóa sp tại vtri i
    				break;// thoat
    			}
    	}
    }
    // xóa toàn bộ giỏi hàng
    public void XoaHet() {
    	ds.clear();
		
	}
    // tong tien
    public long tongTien() {
    	long t=0;
    	for(giohang g : ds) {
    		t += g.getThanhtien();// tổng các thành tiền của từng sp
    	}
		return t;
    }
}

