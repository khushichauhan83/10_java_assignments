package com.mycompany.ass3.que4;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import java.sql.*;
import java.util.*;
import javax.sql.DataSource;

@Stateless
public class BookBean {

@Resource(name="jdbc/ass3_10")
DataSource ds;

public List<Book> getAllBooks() throws Exception{

List<Book> list = new ArrayList<>();

Connection con = ds.getConnection();

PreparedStatement ps = con.prepareStatement("SELECT * FROM BookMaster");

ResultSet rs = ps.executeQuery();

while(rs.next()){

list.add(new Book(
rs.getInt("book_id"),
rs.getString("book_name"),
rs.getDouble("price")
));

}

rs.close();
ps.close();
con.close();

return list;

}

public Book getBook(int id) throws Exception{

Connection con = ds.getConnection();

PreparedStatement ps = con.prepareStatement(
"SELECT * FROM BookMaster WHERE book_id=?");

ps.setInt(1,id);

ResultSet rs = ps.executeQuery();

Book b=null;

if(rs.next()){

b=new Book(
rs.getInt("book_id"),
rs.getString("book_name"),
rs.getDouble("price")
);

}

rs.close();
ps.close();
con.close();

return b;

}








}