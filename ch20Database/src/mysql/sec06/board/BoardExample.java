package mysql.sec06.board;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import mysql.sec06.board.Board;


public class BoardExample {
	// Field
	private static final String className = "com.mysql.cj.jdbc.Driver";
	private static final String connAddr = "jdbc:mysql://localhost:3306/thisisjava";
	private static final String userName = "java";
	private static final String password = "mysql";
	
	private static final String listSQL = "SELECT * FROM boards ORDER BY bno ASC";
	private static final String createSQL = "INSERT INTO boards (btitle, bcontent, bwriter, bdate, bfilename, bfiledata) VALUES (?, ?, ?, now(), ?, ?)";
	private static final String readSQL = "SELECT bno, btitle, bcontent, bwriter, bdate, bfilename, bfiledata FROM boards WHERE bno = ?";
	private static final String updateSQL = "UPDATE boards SET btitle = ?, bcontent = ?, bwriter = ?, bfilename = ?, bfiledata = ? WHERE bno = ?";	
	private static final String deleteSQL = "DELETE FROM boards WHERE bno = ?";
	private static final String clearSQL = "DELETE FROM boards";




	Connection conn = null;
	PreparedStatement pstmt = null;
	ResultSet rs = null;

	private Scanner scanner = new Scanner(System.in);
	
	
	
	// Constructor 
	// 객체 생성과 동시에 DB 연결
	public BoardExample() {
		try {
			Class.forName(className);
			conn  = DriverManager.getConnection(connAddr, userName, password);
		} catch (Exception e) {
			e.printStackTrace();
			exit();
		}
	}


	
	
	
	// Method
	public void list() {
		System.out.println();
		System.out.println("[게시물 목록]");
		displayLine();
		System.out.printf("%-4s %-12s %-20s %-16s %-20s %-20s %-40s\n", "no", "title", "content", "writer",  "date", "filename", "fileData");
		displayLine();
		
		try {
			pstmt = conn.prepareStatement(listSQL);
			rs = pstmt.executeQuery();
			
			while(rs.next()) {
				Board board = new Board();
				board.setBno(rs.getInt("bno"));
				board.setBtitle(rs.getString("btitle"));
				board.setBcontent(rs.getString("bcontent"));
				board.setBwriter(rs.getString("bwriter"));
				board.setBdate(rs.getDate("bdate"));
				board.setBfilename(rs.getString("bfilename"));
				board.setBfiledata(rs.getBlob("bfiledata"));
				
				
				System.out.printf("%-4d %-12s %-20s %-16s %-20s %-20s %-40s\n", 
					board.getBno(),
					board.getBtitle(),
					board.getBcontent(),
					board.getBwriter(),
					board.getBdate(),
					board.getBfilename(),
					board.getBfiledata());
			}
			rs.close();
			pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
			exit();
		}
	}
	
	public void mainMenu() {
		while(true) {
			list();
			System.out.println();
			displayLine();
			System.out.println("메인 메뉴: 1.Create | 2.Read | 3.Clear | 4.Exit");
			System.out.print("메뉴 선택: ");
			String menuNo = scanner.nextLine();
			System.out.println();

			switch(menuNo) {
			case "1": create();
				break;
			case "2": read();
				break;
			case "3": clear();
				break;
			case "4": exit();
				break;
			}
		}
	}
	
	public void create() {
		int option;
		Board board = new Board();
		
		System.out.println("[새 게시물 입력]");
		System.out.print("제목: ");
		board.setBtitle(scanner.nextLine());
		System.out.print("내용: ");
		board.setBcontent(scanner.nextLine());
		System.out.print("작성자: ");
		board.setBwriter(scanner.nextLine());
		System.out.print("파일 이름: ");
		board.setBfilename(scanner.nextLine());
		displayLine();
		
		
		displayBinaryOption();
		option = scanner.nextInt();
		scanner.nextLine();
		
		if (option == 1) {
			try {
				pstmt = conn.prepareStatement(createSQL);
				pstmt.setString(1, board.getBtitle());
				pstmt.setString(2, board.getBcontent());
				pstmt.setString(3, board.getBwriter());
				pstmt.setString(4, board.getBfilename());
				pstmt.setBlob(5, new FileInputStream(board.getBfilename()));
				
				pstmt.executeUpdate();
				
				rs.close();
				pstmt.close();
			} catch (FileNotFoundException e) {
				System.out.println("입력하신 파일 이름이 없습니다.");
			} catch (Exception e) {
				e.printStackTrace();
				exit();
			}
		} else if (option == 2) {
			System.out.println("데이터 생성을 취소합니다.");
		} else {
			System.out.println("잘못된 메뉴 선택");
		}
		
	}
	
	public void read() {
		int bno;
		int subMenu;
		Board board = new Board();
		
		System.out.println("[게시물 읽기]");
		System.out.print("bno: ");
		bno = scanner.nextInt();
		scanner.nextLine();
		
		try {
			pstmt = conn.prepareStatement(readSQL);
			pstmt.setInt(1, bno);
			rs = pstmt.executeQuery();
			
			if(rs.next()) {
				board.setBno(rs.getInt("bno"));
				board.setBtitle(rs.getString("btitle"));
				board.setBcontent(rs.getString("bcontent"));
				board.setBwriter(rs.getString("bwriter"));
				board.setBdate(rs.getDate("Bdate"));
				board.setBfilename(rs.getString("Bfilename"));
				board.setBfiledata(rs.getBlob("Bfiledata"));
				
				System.out.println("#############");
				System.out.println("번호: " + board.getBno());
				System.out.println("제목: " + board.getBtitle());
				System.out.println("내용: " + board.getBcontent());
				System.out.println("작성자: " + board.getBwriter());
				System.out.println("날짜: " + board.getBdate());
				System.out.println("파일 이름: " + board.getBfilename());
				System.out.println("파일 내용: " + board.getBfiledata());		
				
			}				
			displayLine();

			rs.close();
			pstmt.close();
			
			
			System.out.println("보조 메뉴: 1. Update | 2. Delete | 3. List");
			subMenu = scanner.nextInt();
			scanner.nextLine();
			
			switch(subMenu) {
				case 1:
					update(board);
					break;
				case 2:
					delete(board);
					break;
				default:
					break;
			}	
		} catch (Exception e) {
			e.printStackTrace();
			exit();
		} 

	}
	
	public void update(Board board) {
		int subMenu;
		
		System.out.println("[수정 내용 입력]");
		System.out.print("제목: ");
		board.setBtitle(scanner.nextLine());
		System.out.print("내용: ");
		board.setBcontent(scanner.nextLine());
		System.out.print("작성자: ");
		board.setBwriter(scanner.nextLine());
		System.out.print("파일 이름: ");
		board.setBfilename(scanner.nextLine());
		
		// 보조 메뉴 출력
		displayLine();
		displayBinaryOption();
		System.out.print("메뉴 선택: ");
		
		subMenu = scanner.nextInt();
		scanner.nextLine();
		
		if (subMenu == 1) {
			try {
				pstmt = conn.prepareStatement(updateSQL);
				pstmt.setString(1, board.getBtitle());
				pstmt.setString(2, board.getBcontent());
				pstmt.setString(3, board.getBwriter());
				pstmt.setString(4, board.getBfilename());
				pstmt.setBlob(5, new FileInputStream(board.getBfilename()));
				pstmt.setInt(6, board.getBno());
				
				pstmt.executeUpdate();
				pstmt.close();

			} catch (SQLException e) {
				e.printStackTrace();
				exit();
			} catch (FileNotFoundException e) {
				System.out.println("변경을 원하는 파일이 없습니다.");
				e.printStackTrace();
				exit();
			}
			
		} else if (subMenu == 2) {
			System.out.println("업데이트를 취소하셨습니다.");
		} else {
			System.out.println("옵션을 잘못 입력 하였습니다.");
		}
	}
	
	public void delete(Board board) {
		
		try {
			pstmt = conn.prepareStatement(deleteSQL);
			pstmt.setInt(1, board.getBno());
			pstmt.executeUpdate();
			pstmt.close();
		} catch (Exception e) {
			e.printStackTrace();
			exit();
		}
		
	}
	
	public void clear() {
		
		try {
			pstmt = conn.prepareStatement(clearSQL);
			pstmt.executeUpdate();
			pstmt.close();
		} catch (Exception e) {
			e.printStackTrace();
			exit();
		}
	}
	
	public void exit() {
		System.out.println("프로그램을 종료합니다.");
		System.exit(0);
	}

	public static void displayLine() {
		System.out.println("------------------------------------------------------------------------------------------------------------------------------");
	}
	
	public static void displayBinaryOption() {
		System.out.println("보조 메뉴: 1.OK | 2.Cancel");
	}
	
	public static void main(String[] args) {
		BoardExample boardExample = new BoardExample();
		boardExample.mainMenu();
	}
}
