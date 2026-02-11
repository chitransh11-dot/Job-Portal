package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.entity.Job;

public class JobDao {
    private Connection conn;

    public JobDao(Connection conn) {
        super();
        this.conn = conn;
    }

    public boolean addJob(Job j) {
        boolean f = false;
        try {
            // Correct SQL syntax
            String sql = "INSERT INTO job (title, description, category, status, location) VALUES (?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, j.getTitle());
            ps.setString(2, j.getDescription());
            ps.setString(3, j.getCategory());
            ps.setString(4, j.getStatus());
            ps.setString(5, j.getLocation());

            int i = ps.executeUpdate();
            if (i == 1) {
                f = true;
            }
            
        } catch (Exception e) {
            e.printStackTrace(); // Always log the exception to see the real DB error
        }
        return f;       
    }
    public List<Job>getAllJobs(){
    	List<Job> list = new ArrayList<Job>();
    	Job j1 = null;
    	try {
    		String sql="select * from job order by id desc";
    		PreparedStatement ps= conn.prepareStatement(sql);
    		ResultSet rs=ps.executeQuery();
    		while(rs.next()) {
    			j1= new Job();
    		  j1.setId(rs.getInt(1));
    		  j1.setTitle(rs.getString(2));
    		  j1.setDescription(rs.getString(3));
    		  j1.setCategory(rs.getString(4));
    		
    		 
    		  j1.setStatus(rs.getString(5));
    		  j1.setLocation(rs.getString(6));
    		  j1.setPdate(rs.getTimestamp(7)+"");
    		  list.add(j1);
    			
    		}
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
		return list;
    }
    public Job getJobById(int id){
    	
    	Job j1 = null;
    	try {
    		String sql="select * from job where id=?";
    		PreparedStatement ps= conn.prepareStatement(sql);
    		ps.setInt(1, id);
    		ResultSet rs=ps.executeQuery();
    		while(rs.next()) {
    			j1= new Job();
    		  j1.setId(rs.getInt(1));
    		  j1.setTitle(rs.getString(2));
    		  j1.setDescription(rs.getString(3));
    		  j1.setCategory(rs.getString(4));
    		
    		 
    		  j1.setStatus(rs.getString(5));
    		  j1.setLocation(rs.getString(6));
    		  j1.setPdate(rs.getTimestamp(7)+"");
    		 
    			
    		}
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
		return j1;
    }

    public boolean updateJob(Job j) {
    	 boolean f = false;
         try {
             // Correct SQL syntax
             String sql = "UPDATE job SET title=?, description=?, category=?, status=?, location=? WHERE id=?";
             PreparedStatement ps = conn.prepareStatement(sql);
             ps.setString(1, j.getTitle());
             ps.setString(2, j.getDescription());
             ps.setString(3, j.getCategory());
             ps.setString(4, j.getStatus());
             ps.setString(5, j.getLocation());
             ps.setInt(6,j.getId());

             int i = ps.executeUpdate();
             if (i == 1) {
                 f = true;
             }
             
         } catch (Exception e) {
             e.printStackTrace(); // Always log the exception to see the real DB error
         }
         return f;       
    }
    public boolean deleteJob(int id) {
    	boolean f = false;
    	try {
    		String sql ="delete from job where id=?";
    		PreparedStatement ps = conn.prepareStatement(sql);
    		ps.setInt(1, id);
    		int i =ps.executeUpdate();
    		if(i==1) {
    			f=true;
    		}
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
		return f;
    }
    public List<Job>getAllJobsForUser(){
    	List<Job> list = new ArrayList<Job>();
    	Job j1 = null;
    	try {
    		String sql="select * from job where status=? order by id desc";
    		PreparedStatement ps= conn.prepareStatement(sql);
    		ps.setString(1, "Active");    		ResultSet rs=ps.executeQuery();
    		while(rs.next()) {
    			j1= new Job();
    		  j1.setId(rs.getInt(1));
    		  j1.setTitle(rs.getString(2));
    		  j1.setDescription(rs.getString(3));
    		  j1.setCategory(rs.getString(4));
    		
    		 
    		  j1.setStatus(rs.getString(5));
    		  j1.setLocation(rs.getString(6));
    		  j1.setPdate(rs.getTimestamp(7)+"");
    		  list.add(j1);
    			
    		}
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
		return list;
    }
    
    public List<Job> getJobsAndLocationAndCate(String category, String location){
    	List <Job> list = new ArrayList<Job>();
    	Job j =null;
    	try {
    		String sql="select * from job where category=? and location=? order by id DESC";
    		PreparedStatement ps =conn.prepareStatement(sql);
    		ps.setString(1, category);
    		ps.setString(2,location);
    		ResultSet rs= ps.executeQuery();
    		while(rs.next()) {
    			j=new Job();
    			j.setId(rs.getInt(1));
    			j.setTitle(rs.getString(2));
    			j.setDescription(rs.getString(3));
    			j.setCategory(rs.getString(4));
    			j.setLocation(rs.getString(5));
    			j.setStatus(rs.getString(6));
    			j.setPdate(rs.getString(7));
    			list.add(j);
    		}
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	return list;
    }
    
    public List<Job> getJobsAndLocationOrCate(String category, String location){
    	List <Job> list = new ArrayList<Job>();
    	Job j =null;
    	try {
    		String sql="select * from job where category=? or location=? order by id DESC";
    		PreparedStatement ps =conn.prepareStatement(sql);
    		ps.setString(1, category);
    		ps.setString(2,location);
    		ResultSet rs= ps.executeQuery();
    		while(rs.next()) {
    			j=new Job();
    			j.setId(rs.getInt(1));
    			j.setTitle(rs.getString(2));
    			j.setDescription(rs.getString(3));
    			j.setCategory(rs.getString(4));
    			j.setLocation(rs.getString(5));
    			j.setStatus(rs.getString(6));
    			j.setPdate(rs.getString(7));
    			list.add(j);
    		}
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	return list;
    }
    

}