package Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginPageController {
    public Button btnSignIn;
    public TextField txtUserName;
    public PasswordField txtPassword;

    Stage dashboardStage = new Stage();

    public void btnSingInOnAction(ActionEvent actionEvent) {
        if (txtUserName.getText().equals("admin") && txtPassword.getText().equals("admin123")){
            try {
                dashboardStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/dashboard.fxml"))));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            dashboardStage.show();
        }
    }
}
