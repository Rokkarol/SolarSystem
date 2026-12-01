package org.example;

import org.example.model.*;
import org.example.view.HorizonsView;
import org.example.controller.HorizonsController;
import com.fazecast.jSerialComm.SerialPort;

public class Main {
    public static void main(String[] args) throws Exception {

        // Seriellen Port auswählen? (t/f)
       boolean useSerialPort = false;
       SerialService serialService;
        if (useSerialPort) {
            SerialPort port = SerialPortSelector.selectSerialPort();
            serialService = new SerialService(port);
        } else {
            serialService = new SerialService();
        }

        // MVC-Komponenten
        HorizonsView view = new HorizonsView();
        Motor motor = new Motor();
        HorizonsService service = new HorizonsService();

        new HorizonsController(view, motor, service, serialService);

        view.setVisible(true);
    }
}
