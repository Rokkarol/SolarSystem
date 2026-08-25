package org.example.controller;

import org.example.model.*;
import org.example.view.HorizonsView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HorizonsController {

    private HorizonsView view;
    private Motor motor;
    private HorizonsService service;
    private SerialService serialService;
    private double lastAngle;

    public HorizonsController(HorizonsView view,
                              Motor motor,
                              HorizonsService service,
                              SerialService serialService) {
        this.view = view;
        this.motor = motor;
        this.service = service;
        this.serialService = serialService;

        view.addGetDataListener(new GetDataListener());
        view.addSendAngleListener(new SendAngleListener());

        // Buttons
        view.btnSolarEclipse.addActionListener(new ButtonCommandListener("MF"));

        view.btnVehicleOrbit.addActionListener(new ButtonCommandListener("E1"));
        view.btnVehicleOrbitStop.addActionListener(new ButtonCommandListener("E0"));

        view.btnMoonRotation.addActionListener(new ButtonCommandListener("M1"));
        view.btnMoonRotationStop.addActionListener(new ButtonCommandListener("M0"));

        view.btnForward.addActionListener(new ButtonCommandListener("F1"));
        view.btnBackward.addActionListener(new ButtonCommandListener("F-1"));
        view.btnStopDrive.addActionListener(new ButtonCommandListener("X"));

        view.btnSimStart.addActionListener(new ButtonCommandListener("SIM1"));
        view.btnSimStop.addActionListener(new ButtonCommandListener("SIM0"));

    }

    class GetDataListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String input = view.getDateInput();
            if (!input.matches("\\d{8}")) {
                view.setResultText("Ungültiges Format! yyyymmdd verwenden.");
                return;
            }
            String date = input.substring(0, 4) + "-" + input.substring(4, 6) + "-" + input.substring(6, 8);

            try {
                VectorResult earth = service.getHorizonsData(399, date);
                if (earth == null) {
                    view.setResultText("Keine Daten gefunden.");
                    return;
                }
                lastAngle = motor.calculateAngle(earth);
                view.setResultText(earth.toString() + "\nWinkel: " + lastAngle + "°");
            } catch (Exception ex) {
                view.setResultText("Fehler bei API-Anfrage.");
            }
        }
    }

    class SendAngleListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int roundedAngle = (int) lastAngle;
            String command = motor.buildAngleCommand(lastAngle);
            boolean success = serialService.send(command);
            if (success) {
                view.setCommandText("Winkel erfolgreich gesendet: " + roundedAngle + "°");
            } else {
                view.setCommandText("Fehler beim Senden.");
            }
        }
    }
    class ButtonCommandListener implements ActionListener {
        private final String command;
        public ButtonCommandListener(String command) {
            this.command = command;
        }
        @Override
        public void actionPerformed(ActionEvent e) {
            boolean success = serialService.send(command);
            if (success) {
                view.setCommandText("Befehl gesendet: " + command);
            } else {
                view.setCommandText("Fehler beim Senden: " + command);
            }
        }
    }


}
