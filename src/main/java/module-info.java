module ca.ucalgary.hata.cpsc233w24demo3 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ca.ucalgary.hata.cpsc233w24demo3 to javafx.fxml;
    exports ca.ucalgary.hata.cpsc233w24demo3;
}