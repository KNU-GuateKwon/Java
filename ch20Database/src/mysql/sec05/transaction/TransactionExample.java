package mysql.sec05.transaction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionExample {
	private static final String className = "com.mysql.cj.jdbc.Driver";
	private static final String connAddr = "jdbc:mysql://localhost:3306/thisisjava";
	private static final String userName = "java";
	private static final String password = "mysql";
	
	private static final String sql = "UPDATE accounts SET balance = balance + ? WHERE ano = ? ";


	public static void main(String[] args) {
		Connection conn = null;
		PreparedStatement pstmt1 = null;
		PreparedStatement pstmt2 = null;

		
		try {
			Class.forName(className);
			conn = DriverManager.getConnection(connAddr, userName, password);
			
			conn.setAutoCommit(false); // Transaction start
			
			pstmt1 = conn.prepareStatement(sql);
			pstmt1.setInt(1, -10000);
			pstmt1.setString(2,  "111-111-1111");
			int row1 = pstmt1.executeUpdate();
			if (row1 == 0) throw new Exception("출금되지 않았음");
			pstmt1.close();
			
			
			pstmt2 = conn.prepareStatement(sql);
			pstmt2.setInt(1, -10000);
			pstmt2.setString(2,  "111-111-1111");
			int row2 = pstmt2.executeUpdate();
			if (row2 == 0) throw new Exception("입금되지 않았음");
			pstmt2.close();
			
			conn.commit();
			System.out.println("계좌 이체 성공");
			
		} catch (Exception e) {
			try {
				conn.rollback();
			} catch (SQLException e1) {}
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.setAutoCommit(true);
					conn.close();
				} catch (SQLException e) {}
			}
		}
	}

}
