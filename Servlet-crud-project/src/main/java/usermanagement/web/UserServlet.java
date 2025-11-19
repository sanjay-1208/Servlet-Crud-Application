package usermanagement.web;

import jakarta.servlet.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;
import usermanagement.dao.UserDAO;
import usermanagement.model.User;
import java.sql.*;
@WebServlet("/")
public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserDAO userDao ;

	public void init() {
		userDao = new UserDAO();
	}

	public UserServlet() {
		super();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String path = request.getServletPath();
		try {

			switch (path) {
			case "/new":
				newForm(request, response);
				break;
			case "/insert":
				insert(request, response);
				break;
			case "/edit":
				editForm(request, response);
				break;
			case "/update":
				update(request, response);
				break;
			case "/delete":
				delete(request, response);
				break;
			default:
				showUsers(request, response);
				break;
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}
	private void newForm(HttpServletRequest request,HttpServletResponse response) 
			throws ServletException, IOException
	{
		RequestDispatcher rd=request.getRequestDispatcher("user-form.jsp");
		rd.forward(request,response);
	}
	
    private void insert(HttpServletRequest request,HttpServletResponse response)
    throws ServletException,IOException
    {
    	String name=request.getParameter("name");
    	String email=request.getParameter("email");
    	String country = request.getParameter("country");
    	User user=new User(name,email,country);
        userDao.insertUser(user);
        response.sendRedirect("list");
    	
    }
    
    private void editForm(HttpServletRequest request,HttpServletResponse response) 
    throws ServletException,IOException
    {
    	int id=Integer.parseInt(request.getParameter("id"));
    	User existingUser= userDao.selectUser(id);
    	request.setAttribute("user",existingUser);
    	RequestDispatcher rd=request.getRequestDispatcher("user-form");
    	rd.forward(request, response);
    	
    }
    
    private void update(HttpServletRequest request,HttpServletResponse response) 
    throws SQLException,ServletException,IOException
    {
    	int id=Integer.parseInt(request.getParameter("id"));
    	String name=request.getParameter("name");
    	String email=request.getParameter("email");
    	String country=request.getParameter("country");
    	User user=new User(id,name,email,country);
    	userDao.updateUser(user);
    	response.sendRedirect("list");
    }
    
    private void delete(HttpServletRequest request,HttpServletResponse response)
    throws SQLException,ServletException,IOException
    {
    	int id=Integer.parseInt(request.getParameter("id"));
    	userDao.deleteUser(id);
    	response.sendRedirect("list");
    }
    
    private void showUsers(HttpServletRequest request,HttpServletResponse response)
    throws SQLException,ServletException,IOException
    {
    	List<User> users=userDao.selectAllUsers();
    	request.setAttribute("users", users);
    	RequestDispatcher rd=request.getRequestDispatcher("users-list");
    	rd.forward(request, response);
    }
    
}
