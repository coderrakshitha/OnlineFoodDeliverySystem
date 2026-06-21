package com.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.DAO.UserDAO;
import com.model.User;
import com.utility.DBconnection;

public class UserDAOImpl implements UserDAO{
	
	private static final String INSERT_QUERY="INSERT INTO user(user_name,password,email,address,roll,last_login_date)"
			+ " VALUES(?,?,?,?,?,?)";
	private static final String SELECT_QUERY="SELECT * FROM user WHERE user_id=?";
	private static final String SELECT_QUERY_02="SELECT * FROM user";
	private static final String UPDATE_QUERY="UPDATE user SET user_name = ?,  password= ?, "
			+ " email=?, address=?, last_login_date=? WHERE user_id=?";
	private static final String SELECT_QUERY_03 ="SELECT * FROM user WHERE user_name = ? OR email = ?";

	@Override
	public int addUser(User u) {
		
		int result=0;
		Connection con=DBconnection.getConnection();
		try {
			PreparedStatement pstmt=con.prepareStatement(INSERT_QUERY);
			
			pstmt.setString(1, u.getUser_name());
			pstmt.setString(2, u.getPassword());
			pstmt.setString(3, u.getEmail());
			pstmt.setString(4, u.getAddress());
			pstmt.setString(5, u.getRoll());
			pstmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			
			result =pstmt.executeUpdate();
			System.out.println(result);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public void updateUser(User u) {
		Connection con=DBconnection.getConnection();
		
		try {
			PreparedStatement pstmt=con.prepareStatement(UPDATE_QUERY);
			
			pstmt.setString(1, u.getUser_name());
			pstmt.setString(2, u.getPassword());
			pstmt.setString(3, u.getEmail());
			pstmt.setString(4, u.getAddress());
			pstmt.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
			pstmt.setInt(6, u.getUser_id());
			
			int res=pstmt.executeUpdate();
			System.out.println(res);
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteUser(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public User getUser(int id) {
		User u=null;
		Connection con=DBconnection.getConnection();
		try {
			PreparedStatement pstmt=con.prepareStatement(SELECT_QUERY);
			
			pstmt.setInt(1, id);
			
			ResultSet result=pstmt.executeQuery();
			
			while(result.next()) {
				u=getUserByResult(result);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return u;
	}
	

	@Override
	public List<User> getAllUser() {
		ArrayList allUser=new ArrayList<User>();
		
		User u=null;
		Connection con=DBconnection.getConnection();
		try {
			Statement stmt=con.createStatement();
			ResultSet res=stmt.executeQuery(SELECT_QUERY_02);
			
			while(res.next()) {
				u=getUserByResult(res);
				allUser.add(u);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return allUser;
	}
	
	public static User getUserByResult(ResultSet result) throws SQLException{
		int userid=result.getInt("user_id");
		String name=result.getString("user_name");
		String password=result.getString("password");
		String email=result.getString("email");
		String address=result.getString("address");
		String roll=result.getString("roll");
		Timestamp created_date=result.getTimestamp("created_date");
		Timestamp last_login_date=result.getTimestamp("last_login_date");
		
		User u=new User(userid,name,password,email,address,roll,created_date,last_login_date);
		return u;
	}

	@Override
	public User getUserByUsernameOrEmail(String usernameOrEmail) {
		
		Connection con=DBconnection.getConnection();
		User u=null;
		try {
			PreparedStatement pstmt=con.prepareStatement(SELECT_QUERY_03);
			
			pstmt.setString(1, usernameOrEmail);
	        pstmt.setString(2, usernameOrEmail);
	        
	        ResultSet res = pstmt.executeQuery();
	        
	        while(res.next()) {
			  u=getUserByResult(res);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return u;
	}

	

}
