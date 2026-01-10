package mysql.sec04.select;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserSelectExample {
	private static final String className = "com.mysql.cj.jdbc.Driver";
	private static final String connAddr = "jdbc:mysql://localhost:3306/thisisjava";
	private static final String userName = "java";
	private static final String password = "mysql";
	
	private static final String sql = "SELECT userid, username, userpassword, userage, useremail FROM users WHERE userid = ?";

	public static void main(String[] args) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		try {
			Class.forName(className);
			
			conn = DriverManager.getConnection(connAddr, userName, password);
			
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, "winter");
			
			 rs = pstmt.executeQuery();
			if (rs.next()) {
				User user = new User();
				user.setUserId(rs.getString("userid"));
				user.setUserName(rs.getString("userName"));
				user.setUserPassword(rs.getString("userPassword"));
				user.setUserAge(rs.getInt(4));
				user.setUserEmail(rs.getString(5));
				System.out.println(user);

			} else {
				System.out.println("사용자 아이디가 존재하지 않음");
			}
			
			rs.close();
			pstmt.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch(SQLException e) {}
			}
		}
	}

}
