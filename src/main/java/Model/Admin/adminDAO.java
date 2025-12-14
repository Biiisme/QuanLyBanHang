package Model.Admin;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Model.KetNoi.KetNoi;



public class adminDAO {
    
    public admin ktDangNhapAD(String tendn, String pass) throws Exception {
    	KetNoi kn= new KetNoi();
    	kn.ketnoi();
    	
       
        String sql = "SELECT * FROM Admin WHERE username = ? AND password = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, tendn.trim());
        cmd.setString(2, pass.trim());
        
        System.out.println("USERNAME: [" + tendn + "]");
        System.out.println("PASSWORD: [" + pass + "]");

        ResultSet rs = cmd.executeQuery();

        admin ad = null;
        if (rs.next()) {
        	ad = new admin(
                rs.getInt("admin_id"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getString("hoten")
            );
        }

        rs.close();
        kn.cn.close();

        return ad;
    }
}
