package org.example.model;

import com.fazecast.jSerialComm.SerialPort;
import java.util.Scanner;

public class SerialPortSelector {

    public static SerialPort selectSerialPort() {
        SerialPort[] ports = SerialPort.getCommPorts();
        if (ports.length == 0) {
            System.err.println("Kein serieller Port gefunden.");
            System.exit(1);
        }

        System.out.println("Verfügbare serielle Ports:");
        for (int i = 0; i < ports.length; i++) {
            System.out.printf("[%d] %s (%s)%n", i + 1, ports[i].getSystemPortName(), ports[i].getDescriptivePortName());
        }

        System.out.print("Bitte die Nummer des gewünschten Ports eingeben: ");
        Scanner scanner = new Scanner(System.in);
        int choice = -1;
        while (choice < 1 || choice > ports.length) {
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                scanner.next();
            }
        }
        SerialPort selectedPort = ports[choice - 1];
        selectedPort.setBaudRate(9600);
        System.out.println("Ausgewählter Port: " + selectedPort.getSystemPortName());
        return selectedPort;
    }
}
