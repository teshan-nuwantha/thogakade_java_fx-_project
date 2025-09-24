package controller.roomController;

import DB.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.RoomDetails;

import java.sql.*;

public class RoomManagementController implements RoomManagementService{

    @Override
    public void addRoomDetails(RoomDetails roomD){
        String SQL = "INSERT INTO rooms(room_number, room_type, price_per_night, description, room_status) VALUES(?,?,?,?,?);";

        try {
           Connection connection = DBConnection.getInstanse().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);

            preparedStatement.setObject(1,roomD.getRoomNumber());
            preparedStatement.setObject(2,roomD.getRoomType());
            preparedStatement.setObject(3,roomD.getPricePerNight());
            preparedStatement.setObject(4,roomD.getDescription());
            preparedStatement.setObject(5,roomD.getRoomStatus());

            preparedStatement.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void getName() {

    }

    public void deleteRoomDetails(int txtRoomNumber){

    }

    public void getloadroomdetails(){

    }
    @Override
    public ObservableList<RoomDetails> getAllRoomDetails (){

        ObservableList<RoomDetails> roomDetails = FXCollections.observableArrayList();
        try {
            Connection connection = DBConnection.getInstanse().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("Select * FROM rooms;");
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                roomDetails.add(new RoomDetails(
                                resultSet.getInt("room_number"),
                                resultSet.getString("room_type"),
                                resultSet.getDouble("price_per_night"),
                                resultSet.getString("description"),
                                resultSet.getString("room_status")
                        )
                );
            }

//            System.out.println(roomDetails);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return roomDetails;
    }

    public void deleteRoomDetails(String roomNumber){
        Connection connection= null;
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/hotel_reservation","root","1234");
            PreparedStatement pstm = connection.prepareStatement("Delete from rooms where room_number=  ?");

            pstm.setObject(1,roomNumber);
            pstm.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
