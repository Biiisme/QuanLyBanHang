package Model.Admin;

public class adminbo {
    adminDAO addao = new adminDAO();

    public admin ktDangNhapAD(String un, String pass) throws Exception {
        return addao.ktDangNhapAD(un, pass);
    }
}
