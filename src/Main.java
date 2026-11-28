//Step 1 : Import

import java.sql.*;

public class Main{
    public static void main(String[] args) throws Exception {

        //Step 2 : Load and Register the Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        //Step 3 : Establish a connection
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcdemo", "root", "3111");

        //Step 4 : Create a Statement
        Statement st = con.createStatement();

        //Write a Query
        String sql = "select * from Employee";

        //Step 5 : Execute the Query
        ResultSet rs = st.executeQuery(sql);

        //Step 6 : Process the Output

        while(rs.next())
        {
            System.out.println("Id is: " + rs.getInt("id") + " Name is: " + rs.getString("name") + " Salary is: " + rs.getInt("salary"));
        }


        //Crud Operation
        String create = "create table student(id int , name varchar(10) ,  age int)";
        st.executeUpdate(create);

        String insert = "insert into student(id, name, age) values (1 , 'Raju' , 10)";
        st.executeUpdate(insert);

        String Update = "update student set name = 'Raju Bhai' , age = 10 ";
        st.executeUpdate(Update);

        String Delete = "delete from student where id = 1";
        st.executeUpdate(Delete);


        //Prepared Statement

        PreparedStatement ps = con.prepareStatement("insert into Employee values(?,?,?)");
        ps.setInt(1, 4);
        ps.setString(2, "Ben10");
        ps.setDouble(3,1000000.00);

        ps.executeUpdate();

        ps = con.prepareStatement("select * from Employee");
        ResultSet rss = ps.executeQuery();
        while(rss.next()){
            System.out.println("Id is: " + rss.getInt("id") + " Name is: " + rss.getString("name") + " Salary is: " + rss.getInt("salary"));
        }


        //Step 7 : Close a Connection
        con.close();
        System.out.println("DB is Closed");

    }
}