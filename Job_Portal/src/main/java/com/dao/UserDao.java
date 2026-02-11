package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.entity.User;

public class UserDao {
    private Connection conn;

    public UserDao(Connection conn) {
        this.conn = conn;
    }

    public boolean addUser(User u) {
        boolean f = false;
        try {
            String sql = "INSERT INTO new_table(name,email,password,qualification,role) VALUES (?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);

          
            ps.setString(1, u.getName());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPassword());
            ps.setString(4, u.getQualification());
            ps.setString(5, u.getRole());  

            int i = ps.executeUpdate(); 
            if (i == 1) {
                f = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f;
    }
    public User login(String em, String ps) {
        User u = null;
        try {
            String sql = "SELECT * FROM new_table WHERE email=? AND password=?";
            PreparedStatement ps1 = conn.prepareStatement(sql);
            ps1.setString(1, em);  
            ps1.setString(2, ps);  

            ResultSet rs = ps1.executeQuery();
            if (rs.next()) {
                u = new User();
                u.setId(rs.getInt("id"));              
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                u.setQualification(rs.getString("qualification"));
                u.setRole(rs.getString("role"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return u;
    }

	public boolean updateUser(User u) {
	boolean f= false;
	try {
		String sql ="update new_table set name=?, qualification=?,  email=?, password=? where id=?";
		PreparedStatement ps = conn.prepareStatement(sql);
		ps.setString(1, u.getName());
		ps.setString(2, u.getQualification());
		ps.setString(3, u.getEmail());
		ps.setString(4, u.getPassword());
		ps.setInt(5, u.getId());
		
		int i = ps.executeUpdate();
		if(i==1) {
			f = true;
		}
		
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	return f;
		
	}
}