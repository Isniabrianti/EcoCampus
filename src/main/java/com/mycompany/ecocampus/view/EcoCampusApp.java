
package com.mycompany.ecocampus.view;

import com.mycompany.ecocampus.controller.LoginController;
import com.mycompany.ecocampus.controller.LaporanController;

import javafx.application.Application;
import javafx.stage.Stage;

public class EcoCampusApp extends Application {

    @Override
    public void start(Stage stage) {

        LoginController loginController = new LoginController();
        LaporanController laporanController = new LaporanController();

        EcoCampusGUI gui = new EcoCampusGUI(
                stage,
                loginController,
                laporanController
        );

        gui.tampilkanLogin();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
