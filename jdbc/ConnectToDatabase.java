package jdbc;


     import java.sql.*;
     
        
public class ConnectToDatabase {

    public static void main(String[] args) {
        ConnectToDatabase db = new ConnectToDatabase();
        String url = "jdbc:mysql://localhost:3306/";
        String user = "root";
        String password = "admin";
         try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager
            .getConnection(url, user, password);
            System.out.println("Connected to database successfully!");
        //   db.inserData(conn, 5, "David", 32); 
       // db.readData(conn, 4);
       //db.updateData(conn, 35);
       db.deleteData(conn, 3);
            conn.close();
         } catch (SQLException e) {
            e.printStackTrace();
         }
  catch (Exception x) {
    x.printStackTrace();
          }
         }




          public void inserData(Connection conn, int id, String name, int age){
            try{
               String sql = "INSERT INTO school.student (id, name, age) VALUES (?,?,?)";


               PreparedStatement pstmt = conn.prepareStatement(sql);
               pstmt.setInt(1, id);
               pstmt.setString(2, name);
               pstmt.setInt(3, age);    
               pstmt.executeUpdate();
               
               
               System.out.println("Data inserted successfully!");
               pstmt.close();
               conn.close();
              } catch (SQLException e) {
               e.printStackTrace();
                       }   

            }

            public void readData(Connection conn, int userId) throws SQLException { 
               String readSQL = "SELECT id, name, age FROM  school.student WHERE id = ?";
               String readSQL2 = "Select * from school.student";
               PreparedStatement readStmt = conn.prepareStatement(readSQL2);
               
               
               // Set parameter and execute
               //readStmt.setInt(1, userId);
               ResultSet rs = readStmt.executeQuery();


               // Process results
               while (rs.next()) {
                  int id = rs.getInt("id");
                  String name = rs.getString("name"); 
                  int age = rs.getInt("age");
                  // Use the data
                  System.out.println("Name: " + name+ ", Age: "+ age + ", Id: "+ id);
               }
                 
               // Clean up
               rs.close();
               readStmt.close();

            }
    

            public void updateData(Connection conn, int age) throws SQLException {


               String sql = "UPDATE school.student SET age = ? WHERE id = ?"; 

               PreparedStatement stmt = conn.prepareStatement(sql);
               stmt.setInt(1, age); // New age
               stmt.setInt(2, 2); // student ID

               int rowsAffected = stmt.executeUpdate();
            System.out.println("Rows Updated: " + rowsAffected);
            
            
            conn.close();


            }



            public void deleteData(Connection conn, int userId) throws SQLException {

               String sql = "DELETE FROM school.student WHERE id = ?";

               PreparedStatement stmt = conn.prepareStatement(sql);
               stmt.setInt(1, userId); // New salary
                //stmt.setInt(2, 3); // Employee ID

               int rowsAffected = stmt.executeUpdate();
                  System.out.println("Rows Deleted: " + rowsAffected);

                  conn.close();
            }
         
}