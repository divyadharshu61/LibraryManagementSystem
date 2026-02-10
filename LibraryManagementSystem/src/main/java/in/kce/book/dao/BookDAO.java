package in.kce.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import in.kce.book.bean.AuthorBean;
import in.kce.book.bean.BookBean;
import in.kce.book.util.DBUtil;

public class BookDAO {

    public int createBook(BookBean bookBean) {

        Connection con = DBUtil.getDBConnection();
        String query =
            "INSERT INTO Book_Tbl VALUES (?,?,?,?,?)";

        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, bookBean.getISBN());
            ps.setString(2, bookBean.getBookName());
            ps.setString(3, String.valueOf(bookBean.getBookType()));
            ps.setInt(4, bookBean.getAuthor().getAuthorCode());
            ps.setFloat(5, bookBean.getCost());

            return ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public BookBean fetchBook(String isbn) {

        Connection con = DBUtil.getDBConnection();

        String query =
            "SELECT b.ISBN, b.Book_title, b.Book_type, b.Book_cost, " +
            "a.Author_code, a.Author_name, a.contact_no " +
            "FROM Book_Tbl b JOIN Author_Tbl a " +
            "ON b.Author_code = a.Author_code " +
            "WHERE b.ISBN=?";

        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, isbn);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                BookBean book = new BookBean();
                book.setISBN(rs.getString(1));
                book.setBookName(rs.getString(2));
                book.setBookType(rs.getString(3).charAt(0));
                book.setCost(rs.getFloat(4));

                AuthorBean author = new AuthorBean();
                author.setAuthorCode(rs.getInt(5));
                author.setAuthorName(rs.getString(6));
                author.setContactNo(rs.getLong(7));

                book.setAuthor(author);
                return book;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
