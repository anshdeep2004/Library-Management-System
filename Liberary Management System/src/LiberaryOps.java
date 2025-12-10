import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LiberaryOps {
    public void addBook(Books book) {
        ConnectDB connect = new ConnectDB();
        Connection conn = connect.connect();
        try {
            String addBookQuery = "Insert into books(title, author, isAvailable) values(?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(addBookQuery);
            pst.setString(1, book.getTitle());
            pst.setString(2, book.getAuthor());
            pst.setBoolean(3, book.getIsAvailable());
            pst.execute();
            pst.close();
            conn.close();
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void registerMember(Members mem) {
        ConnectDB connect = new ConnectDB();
        Connection conn = connect.connect();
        try {
            String addMemQuery = "Insert into members(name, contact) values(?, ?)";
            PreparedStatement pst = conn.prepareStatement(addMemQuery);
            pst.setString(1, mem.getName());
            pst.setString(2, mem.getContact());

            pst.execute();
            pst.close();
            conn.close();
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isBookAvailable(int bookId) {
        ConnectDB connect = new ConnectDB();
        Connection conn  = connect.connect();
        try {
            String checkBookQuery = "Select isAvailable from books where id = ?";
            PreparedStatement pst = conn.prepareStatement(checkBookQuery);
            pst.setInt(1, bookId);
            ResultSet rs = pst.executeQuery();
            if(rs.next()) {
                return rs.getBoolean("isAvailable");
            }
            else {
                return false;
            }
        }
        catch(Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isMemMatch(int bookId, int memId) {
        ConnectDB connect = new ConnectDB();
        Connection conn  = connect.connect();

        try {
            String isMemMatchQuery = "Select memId from issued where bookId = " + bookId;
            Statement st = conn.createStatement();
            ResultSet checkMem = st.executeQuery(isMemMatchQuery);
            if(checkMem.next()) {
                return checkMem.getInt("memId") == memId;
            }
            else {
                return false;
            }
        }
        catch(Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void issueBook(int bookId, int memId) {
        ConnectDB connect = new ConnectDB();
        Connection conn = connect.connect();

        try {
            String updateBooksQuery = "Update books set isAvailable  = false where Id = ?";
            PreparedStatement pst1 = conn.prepareStatement(updateBooksQuery);
            pst1.setInt(1, bookId);
            pst1.executeUpdate();
            
            String updateIssueQuery = "Insert into issued(bookId, memId, issue_Date) values(?, ?, Current_date)";
            PreparedStatement pst2 =  conn.prepareStatement(updateIssueQuery);
            pst2.setInt(1, bookId);
            pst2.setInt(2, memId);
            pst2.execute();

            pst1.close();
            pst2.close();
            conn.close();
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void returnBook(int bookId, int memId) {
        ConnectDB connect = new ConnectDB();
        Connection conn = connect.connect();

        try {
            String updateBooksQuery = "Update books set isAvailable = true where Id = ?";
            PreparedStatement pst1 = conn.prepareStatement(updateBooksQuery);
            pst1.setInt(1, bookId);
            pst1.executeUpdate();
            
            String deleteIssuedQuery = "Update issued set return_date = Current_date where bookId = ? and memId = ?";
            PreparedStatement pst2 = conn.prepareStatement(deleteIssuedQuery);
            pst2.setInt(1, bookId);
            pst2.setInt(2, memId);
            pst2.execute();

            pst1.close();
            pst2.close();
            conn.close();
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }

    public ResultSet getAllBooks() {
        ConnectDB connect = new ConnectDB();
        Connection conn = connect.connect();
        try {
            String allBooksQuery = "Select * from books";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(allBooksQuery);
            return rs;
        }
        catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public ResultSet getAllIssuedBooks() {
        ConnectDB connect = new ConnectDB();
        Connection conn = connect.connect();
        try {
            String allBooksQuery = "Select * from books where isAvailable = false";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(allBooksQuery);
            return rs;
        }
        catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public ResultSet getAllAvailableBooks() {
        ConnectDB connect = new ConnectDB();
        Connection conn = connect.connect();
        try {
            String allBooksQuery = "Select * from books where isAvailable = true";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(allBooksQuery);
            return rs;
        }
        catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}