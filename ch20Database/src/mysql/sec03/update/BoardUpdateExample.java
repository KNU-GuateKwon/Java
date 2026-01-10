package mysql.sec03.update;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BoardUpdateExample {
	private static final String className = "com.mysql.cj.jdbc.Driver";
	private static final String connAddr = "jdbc:mysql://localhost:3306/thisisjava";
	private static final String userName = "java";
	private static final String password = "mysql";
	
	private static final String sql = "UPDATE boards SET btitle = ?, bcontent = ?, bfilename = ?, bfiledata = ? WHERE bno = ?";
	
	public static void main(String[] args) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		
		try {
			Class.forName(className);
			
			conn = DriverManager.getConnection(connAddr, userName, password);
			
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, "눈사람");
			pstmt.setString(2, "눈으로 만든 사람");
			pstmt.setString(3, "snowman.jpg");
			pstmt.setBlob(4, new FileInputStream("src/mysql/sec02/insert2/snow.jpg"));
			pstmt.setInt(5,  1);
			
			int rows = pstmt.executeUpdate();
			System.out.println("수정된 행 수:" + rows);
			
			pstmt.close();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {}
			}
		}
	}

}
