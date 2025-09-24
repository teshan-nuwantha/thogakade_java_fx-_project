package controller.customerController;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.CustomerDetails;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class CustomerManagementFormController implements Initializable {


    ObservableList <CustomerDetails> customerDetails = FXCollections.observableArrayList();

    @FXML
    private JFXButton btnAdd;

    @FXML
    private JFXButton btnClear;

    @FXML
    private JFXButton btnDelete;

    @FXML
    private JFXButton btnUpdate;

    @FXML
    private TableColumn<?, ?> colAddress;

    @FXML
    private TableColumn<?, ?> colCustomerName;

    @FXML
    private TableColumn<?, ?> colEmail;

    @FXML
    private TableColumn<?, ?> colPhone;

    @FXML
    private TableView<CustomerDetails> tblCustomerDetails;

    @FXML
    private JFXTextField txtAddress;

    @FXML
    private JFXTextField txtEmail;

    @FXML
    private JFXTextField txtName;

    @FXML
    private JFXTextField txtPhoneNumber;

    @FXML
    void btnAddOnAction(ActionEvent event) {
        String name = txtName.getText();
        String email = txtEmail.getText();
        String phone  = txtPhoneNumber.getText();
        String address = txtAddress.getText();

        String SQL = "INSERT INTO customers(name,email,phone,address) VALUES(?,?,?,?)";

        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/hotel_reservation","root","1234");
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);

            preparedStatement.setObject(1,name);
            preparedStatement.setObject(2,email);
            preparedStatement.setObject(3,phone);
            preparedStatement.setObject(4,address);

            preparedStatement.executeUpdate();
            loadCustomerDetails();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }





    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtName.setText(null);
        txtEmail.setText(null);
        txtAddress.setText(null);
        txtPhoneNumber.setText(null);

    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {

    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {

    }

    private ObservableList<CustomerDetails>  loadCustomerDetails (){
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/hotel_reservation","root","1234");
            PreparedStatement preparedStatement = connection.prepareStatement("Select * FROM customers;");
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()){
                customerDetails.add( new CustomerDetails(
                        resultSet.getString("customer_id"),
                        resultSet.getString("name"),
                        resultSet.getString("email"),
                        resultSet.getString("phone"),
                        resultSet.getString("address")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return customerDetails;


    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colCustomerName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));


        tblCustomerDetails.setItems(loadCustomerDetails());
    }
}
