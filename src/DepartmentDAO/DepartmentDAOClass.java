package DepartmentDAO;

import DBconnection.DBconnectionclass;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DepartmentDAOClass {



    public void addDepartment(String deptName) throws SQLException {

        Connection connection = DBconnectionclass.getConnection();

        String query = "INSERT INTO department(name) values(?);";
        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setString(1,deptName);
        int i = preparedStatement.executeUpdate();

        System.out.println("Record inserted successfull!");

    }




    public void updateDepartment(int id, String deptName)throws SQLException{
        Connection connection = DBconnectionclass.getConnection();

        String query = "UPDATE department SET name = ? where id = ?;";

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setString(1 , deptName);
        preparedStatement.setInt(2, id);

        int i = preparedStatement.executeUpdate();

        System.out.println("Records updated successfull!");
    }
}