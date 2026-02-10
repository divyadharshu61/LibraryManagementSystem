package in.kce.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import in.kce.book.bean.AuthorBean;
import in.kce.book.util.DBUtil;

public class AuthorDAO {
	public AuthorBean getAuthor(String authorName) {

	    Connection con = DBUtil.getDBConnection();
	    String query = "SELECT * FROM Author_Tbl WHERE Author_name=?";

	    try {
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setString(1, authorName);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            AuthorBean author = new AuthorBean();
	            author.setAuthorCode(rs.getInt("Author_code"));
	            author.setAuthorName(rs.getString("Author_name"));
	            author.setContactNo(rs.getLong("contact_no"));
	            return author;
	        } else {
	            System.out.println("AUTHOR NOT FOUND IN DB: " + authorName);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}
}
