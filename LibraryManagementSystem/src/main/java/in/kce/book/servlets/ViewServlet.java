package in.kce.book.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import in.kce.book.bean.BookBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();
        BookBean book = (BookBean) session.getAttribute("book");

        out.println("<html><body>");
        out.println("<h2>Book Details</h2>");
        out.println("ISBN: " + book.getISBN() + "<br>");
        out.println("Title: " + book.getBookName() + "<br>");
        out.println("Type: " + book.getBookType() + "<br>");
        out.println("Author: " + book.getAuthor().getAuthorName() + "<br>");
        out.println("Contact: " + book.getAuthor().getContactNo() + "<br>");
        out.println("Cost: " + book.getCost());
        out.println("</body></html>");
    }
}
