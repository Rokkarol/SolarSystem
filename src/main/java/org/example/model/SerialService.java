package org.example.model;

import java.io.OutputStream;
import com.fazecast.jSerialComm.SerialPort;

public class SerialService {

    private SerialPort port;
    private OutputStream outputStream;

    public SerialService(SerialPort port) throws Exception {
        this.port = port;
        this.port.setBaudRate(9600);
        if (!port.openPort()) throw new Exception("Port konnte nicht geöffnet werden.");
        outputStream = port.getOutputStream();
    }

    public SerialService(){}

    public boolean send(String message) {
        if (port==null){
            return true;
        }
        try {
            outputStream.write(message.getBytes());
            outputStream.flush();
            System.out.println("Befehl gesendet: " + message);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
