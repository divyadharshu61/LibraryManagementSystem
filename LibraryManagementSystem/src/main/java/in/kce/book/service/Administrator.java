package in.kce.book.service;

import in.kce.book.bean.BookBean;
import in.kce.book.dao.BookDAO;

public class Administrator {

    public String addBook(BookBean bookBean) {

        if(bookBean==null||bookBean.getISBN().isEmpty()||bookBean.getBookName().isEmpty()||bookBean.getBookType() == ' '||(bookBean.getBookType() != 'G' && bookBean.getBookType() != 'T')||
				bookBean.getCost()==0||bookBean.getAuthor().getAuthorName().isEmpty()) {
			return "INVALID";
		}
        BookDAO dao = new BookDAO();
        int result = dao.createBook(bookBean);

        return (result > 0) ? "SUCCESS" : "FAILURE";
    }

    public BookBean viewBook(String isbn) {
        return new BookDAO().fetchBook(isbn);
    }
}
