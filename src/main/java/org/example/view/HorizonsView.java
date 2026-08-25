package org.example.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class HorizonsView extends JFrame {

    private JTextField dateField = new JTextField(10);
    private JTextArea resultArea = new JTextArea(10,30);
    private JTextArea commandArea = new JTextArea(10,30);

    public JButton getDataButton = new JButton("Daten abrufen");
    public JButton sendAngleButton = new JButton("Winkel senden");
    public JButton btnSolarEclipse = new JButton("Sonnenfinsternis Start");
    public JButton btnVehicleOrbit = new JButton("Erdrotation Start");
    public JButton btnMoonRotation = new JButton("Monddrehung Start");
    public JButton btnVehicleOrbitStop = new JButton("Erdrotation Stopp");
    public JButton btnMoonRotationStop = new JButton("Mondrotation Stopp");
    public JButton btnForward = new JButton("Fahrt vorwärts");
    public JButton btnBackward = new JButton("Fahrt rückwärts");
    public JButton btnStopDrive = new JButton("Ende Dauerfahrt");

    public JButton btnSimStart = new JButton("Simulation Start");
    public JButton btnSimStop = new JButton("Simulation Stopp");


    public HorizonsView() {
        setTitle("Horizons Client");
        setSize(400,600);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("Datum (yyyymmdd):"));
        add(dateField);
        add(getDataButton);
        add(new JScrollPane(resultArea));
        add(btnSolarEclipse);
        add(btnVehicleOrbit);
        add(btnMoonRotation);
        add(btnVehicleOrbitStop);
        add(btnMoonRotationStop);
        add(btnForward);
        add(btnBackward);
        add(btnStopDrive);

        add(btnSimStart);
        add(btnSimStop);

        add(sendAngleButton);
        add(new JScrollPane(commandArea));

        resultArea.setEditable(false);
        commandArea.setEditable(false);
    }

    public String getDateInput() { return dateField.getText(); }
    public void setResultText(String text) { resultArea.setText(text); }
    public void setCommandText(String text) { commandArea.setText(text); }

    public void addGetDataListener(ActionListener listener) { getDataButton.addActionListener(listener); }
    public void addSendAngleListener(ActionListener listener) { sendAngleButton.addActionListener(listener); }
}
