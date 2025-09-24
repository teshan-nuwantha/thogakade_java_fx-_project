package controller.roomController;

import javafx.collections.ObservableList;
import model.RoomDetails;

interface RoomManagementService {

      void addRoomDetails(RoomDetails roomD);
      void getName();

      ObservableList<RoomDetails> getAllRoomDetails();
    
}
