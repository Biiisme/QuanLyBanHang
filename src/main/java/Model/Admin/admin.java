package Model.Admin;

public class admin {
	 private int admin_id;
	    private String username;
	    private String password;
	    private String hoten;
		public int getAdmin_id() {
			return admin_id;
		}
		public void setAdmin_id(int admin_id) {
			this.admin_id = admin_id;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getHoten() {
			return hoten;
		}
		public void setHoten(String hoten) {
			this.hoten = hoten;
		}
		@Override
		public String toString() {
			return "admin [admin_id=" + admin_id + ", username=" + username + ", password=" + password + ", hoten="
					+ hoten + "]";
		}
		public admin(int admin_id, String username, String password, String hoten) {
			super();
			this.admin_id = admin_id;
			this.username = username;
			this.password = password;
			this.hoten = hoten;
		}
		
}
