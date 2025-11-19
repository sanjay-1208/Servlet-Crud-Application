package usermanagement.dao;
import java.sql.*;
import usermanagement.model.User;
import java.util.*;
public class UserDAO {
	
	  private String username="root";
      private String password="pass123";
      private String url="jdbc:mysql://localhost:3306/user?allowPublicKeyRetrieval=true&useSSL=false";
      private final  String selectUser="select name,email,country from users where id=?;";
      private final String insertUser="insert into users values(?,?,?);"; 
      private final String updateUser="update users set name=?,email=?,country=? where id=?;";
      private final String deleteUser="delete from users where id=?";
      private final String selectAllUsers="select * from users;";
      
	   
       public Connection getConnection(){
    	 
           Connection connection=null;
           try {
        	   Class.forName("com.mysql.cj.jdbc.Driver");
        	   connection=DriverManager.getConnection(url, username, password);
        	     
           }
           catch(Exception e) {
        	   System.out.println(e);
           }
           return connection;
       }
       
      public void insertUser(User user) {
    	  try(Connection connection=getConnection();
    		   PreparedStatement ps=connection.prepareStatement(insertUser); ) {
    		  ps.setString(1,user.getName());
    		  ps.setString(2, user.getEmail());
    		  ps.setString(3, user.getCountry());
    		  ps.executeUpdate();
    	  }
    	  catch(Exception e) {
    		  System.out.println(e);
    	  }
    	  
	   }
      public boolean updateUser(User user) throws SQLException{
    	  boolean flag;
    	 try(Connection connection = getConnection();
    		 PreparedStatement ps=connection.prepareStatement(updateUser);
    			 ){
    		 ps.setString(1, user.getName());
    		 ps.setString(2,user.getEmail());
    		 ps.setString(3, user.getCountry());
    		 ps.setInt(4, user.getId());
    		 flag=ps.executeUpdate()>0;
    		
    	 }
    	 
    	 return flag;
      }
      public User selectUser(int id){
    	  User user=null;
    	  try(Connection connection=getConnection();
    		  PreparedStatement ps=connection.prepareStatement(selectUser);
    			  ){
    		  ps.setInt(1, id);
    		  ResultSet result=ps.executeQuery();
    		  while(result.next()) {
    			  String name=result.getString("name");
    			  String email=result.getString("email");
    			  String country=result.getString("country");
    			  user= new User(id,name,email,country);
    		  }
    	  }
    	  catch(Exception e) {
    		  System.out.println(e);
    	  }
    	  
    	return user;
      }
      public boolean deleteUser(int id) throws SQLException {
    	  boolean flag;
    	  try(Connection connection =getConnection();
    			PreparedStatement ps=connection.prepareStatement(deleteUser);
    			  ){
    		  ps.setInt(1, id);
    		  flag=ps.executeUpdate()>0;
    	  }
    	  return flag;
    	
      }
      public List<User> selectAllUsers() throws SQLException{
    	  List<User> users=new ArrayList<>();
    	  try(Connection connection= getConnection();
    		  PreparedStatement ps=connection.prepareStatement(selectAllUsers);
    			  ){
    		  ResultSet rs= ps.executeQuery();
    		  while(rs.next()) {
    			  int id=rs.getInt("id");
    			  String name=rs.getString("name");
    			  String email=rs.getString("email");
    			  String country=rs.getString("country");
    			  users.add(new User(id,name,email,country));		  
    		  }	  
    	  }
    	  return users;
    	
      }
      
}
