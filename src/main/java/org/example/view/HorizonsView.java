package org.example.view;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class HorizonsView extends JFrame {

    private final JTextField dateField = new JTextField(10);
    private final JTextArea commandArea = new JTextArea(3, 20);

    public JButton getDataButton = new JButton("Daten abrufen");
    public JButton sendAngleButton = new JButton("Winkel senden");

    public JButton btnSolarEclipse = new JButton("Start");
    public JButton btnVehicleOrbit = new JButton("Start");
    public JButton btnMoonRotation = new JButton("Start");
    public JButton btnVehicleOrbitStop = new JButton("Stopp");
    public JButton btnMoonRotationStop = new JButton("Stopp");
    public JButton btnForward = new JButton("Vorwärts");
    public JButton btnBackward = new JButton("Rückwärts");
    public JButton btnStopDrive = new JButton("Fahrt Stopp");
    public JButton btnSimStart = new JButton("Start");
    public JButton btnSimStop = new JButton("Stopp");

    private final Color background = new Color(8, 12, 25);
    private final Color panelColor = new Color(25, 32, 50);
    private final Color textColor = new Color(240, 240, 250);
    private final Color blue = new Color(50, 110, 190);

    private final JButton[] buttons = {
            getDataButton, sendAngleButton, btnSolarEclipse,
            btnVehicleOrbit, btnMoonRotation, btnVehicleOrbitStop,
            btnMoonRotationStop, btnForward, btnBackward,
            btnStopDrive, btnSimStart, btnSimStop
    };

    private final OrbitPanel orbitPanel = new OrbitPanel();

    public HorizonsView() {
        setTitle("Horizons Client");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 650));
        setSize(1100, 750);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(background);
        main.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("🌌 HORIZONS CLIENT");
        title.setForeground(textColor);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));

        JPanel date = new JPanel();
        date.setOpaque(false);

        JLabel dateLabel = new JLabel("📅 Datum (yyyymmdd):");
        dateLabel.setForeground(textColor);

        date.add(dateLabel);
        date.add(dateField);
        date.add(getDataButton);

        header.add(title, BorderLayout.WEST);
        header.add(date, BorderLayout.EAST);

        // LINKE SEITE
        JPanel left = new JPanel(new GridLayout(3, 2, 8, 8));
        left.setOpaque(false);

        JPanel simulation = group("🎮 SIMULATION",
                btnSimStart, btnSimStop);

        JPanel earthRotation = group("🌍 ERDROTATION",
                btnVehicleOrbit, btnVehicleOrbitStop);

        JPanel moonRotation = group("🌙 MONDDREHUNG",
                btnMoonRotation, btnMoonRotationStop);

        JPanel driving = group("🚗 FAHRT",
                btnForward, btnBackward);

        JPanel eclipse = group("☀ SONNENFINSTERNIS",
                btnSolarEclipse);

        JPanel resultButtonPanel = group("\uD83D\uDD27 AKTIONEN",
                btnStopDrive);

        left.add(simulation);
        left.add(earthRotation);
        left.add(moonRotation);
        left.add(driving);
        left.add(eclipse);
        left.add(resultButtonPanel);

        // RECHTE SEITE
        JPanel right = new JPanel(new BorderLayout(8, 8));
        right.setOpaque(false);

        JPanel result = group("📊 ERGEBNIS");
        result.setLayout(new BorderLayout());
        result.add(orbitPanel, BorderLayout.CENTER);

        JPanel command = group("🚀 COMMAND AREA");
        command.setLayout(new BorderLayout(8, 0));

        commandArea.setEditable(false);
        commandArea.setLineWrap(true);
        commandArea.setWrapStyleWord(true);
        command.add(commandArea, BorderLayout.CENTER);
        command.add(sendAngleButton, BorderLayout.EAST);

        right.add(result, BorderLayout.CENTER);
        right.add(command, BorderLayout.SOUTH);

        // HAUPTLAYOUT
        JPanel content = new JPanel(new GridLayout(1, 2, 10, 10));
        content.setOpaque(false);
        content.add(left);
        content.add(right);

        main.add(header, BorderLayout.NORTH);
        main.add(content, BorderLayout.CENTER);

        setContentPane(main);

        styleButtons();

        // SKALIERUNG
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent e) {

                float scale = Math.max(1f,
                        Math.min(getWidth() / 900f, 2f));

                Font buttonFont = new Font(
                        "SansSerif", Font.BOLD, (int) (15 * scale));

                for (JButton b : buttons) {
                    b.setFont(buttonFont);
                    b.setPreferredSize(new Dimension(
                            (int) (165 * scale),
                            (int) (50 * scale)));
                }

                title.setFont(new Font(
                        "SansSerif", Font.BOLD, (int) (28 * scale)));

                dateLabel.setFont(new Font(
                        "SansSerif", Font.BOLD, (int) (16 * scale)));

                dateField.setFont(new Font(
                        "SansSerif", Font.PLAIN, (int) (14 * scale)));

                commandArea.setFont(new Font(
                        "Monospaced", Font.PLAIN, (int) (20 * scale)));

                Font borderFont = new Font(
                        "SansSerif", Font.BOLD, (int) (14 * scale));

                JPanel[] panels = {
                        simulation, earthRotation, moonRotation,
                        driving, eclipse, resultButtonPanel,
                        result, command
                };

                for (JPanel panel : panels) {
                    ((TitledBorder) panel.getBorder())
                            .setTitleFont(borderFont);
                    panel.repaint();
                }

                orbitPanel.repaint();
            }
        });
    }

    // PANEL ERSTELLEN
    private JPanel group(String title, JButton... buttons) {
        JPanel panel = new JPanel(new GridBagLayout());

        panel.setBackground(panelColor);

        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(75, 90, 120)),
                title, 0, 0,
                new Font("SansSerif", Font.BOLD, 14), textColor));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.CENTER;

        for (JButton b : buttons) {
            panel.add(b, gbc);
            gbc.gridy++;
        }

        return panel;
    }

    // BUTTONS STYLEN
    private void styleButtons() {
        for (JButton b : buttons) {
            b.setBackground(blue);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            b.setOpaque(true);
            b.setFont(new Font("SansSerif", Font.BOLD, 15));
        }
    }

    // WINKEL ÜBERGEBEN
    public void setOrbitAngle(double angle) {
        orbitPanel.setAngle(angle);
    }

    // GETTER UND SETTER
    public String getDateInput() {
        return dateField.getText();
    }

    public void setCommandText(String text) {
        commandArea.setText(text);
    }

    public void addGetDataListener(ActionListener listener) {
        getDataButton.addActionListener(listener);
    }

    public void addSendAngleListener(ActionListener listener) {
        sendAngleButton.addActionListener(listener);
    }

    // SONNENSYSTEM-GRAFIK
    private class OrbitPanel extends JPanel {

        private double angle = 0;
        private boolean hasAngle = false;

        public OrbitPanel() {
            setBackground(panelColor);
        }

        public void setAngle(double angle) {
            this.angle = angle;
            hasAngle = true;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int width = getWidth();
            int height = getHeight();

            int centerX = width / 2;
            int centerY = height / 2 - height / 20;

            int radius = Math.min(
                    width / 2 - width / 12,
                    (height - height / 4) / 2
            );

            if (radius <= 0) {
                g2.dispose();
                return;
            }

            double scale = Math.max(0.7,
                    Math.min(radius / 180.0, 2.5));

            int sunSize = (int) (44 * scale);
            int earthSize = (int) (26 * scale);
            int sunOutline = (int) (54 * scale);

            // UMLAUFBAHN
            g2.setColor(new Color(130, 145, 170));
            g2.setStroke(new BasicStroke((float) (2 * scale)));

            g2.drawOval(
                    centerX - radius,
                    centerY - radius,
                    radius * 2,
                    radius * 2
            );

            // WINKELMARKIERUNGEN
            g2.setColor(Color.WHITE);
            g2.setFont(new Font(
                    "SansSerif", Font.BOLD, (int) (14 * scale)));

            g2.drawString("0°", centerX + radius + 8, centerY + 5);
            g2.drawString("90°", centerX - 15, centerY - radius - 12);
            g2.drawString("180°", centerX - radius - 45, centerY + 5);
            g2.drawString("270°", centerX - 20, centerY + radius + 22);

            // SONNE
            g2.setColor(Color.YELLOW);
            g2.fillOval(
                    centerX - sunSize / 2,
                    centerY - sunSize / 2,
                    sunSize,
                    sunSize
            );

            g2.setColor(Color.ORANGE);
            g2.setStroke(new BasicStroke((float) (3 * scale)));

            g2.drawOval(
                    centerX - sunOutline / 2,
                    centerY - sunOutline / 2,
                    sunOutline,
                    sunOutline
            );

            // ERDE
            if (hasAngle) {
                double radians = Math.toRadians(angle);

                int earthX = centerX
                        + (int) (radius * Math.cos(radians));

                int earthY = centerY
                        - (int) (radius * Math.sin(radians));

                g2.setColor(new Color(80, 110, 150));
                g2.drawLine(centerX, centerY, earthX, earthY);

                g2.setColor(new Color(40, 130, 255));
                g2.fillOval(
                        earthX - earthSize / 2,
                        earthY - earthSize / 2,
                        earthSize,
                        earthSize
                );

                g2.setColor(new Color(100, 220, 120));

                int greenSize = (int) (12 * scale);

                g2.fillOval(
                        earthX - greenSize / 2,
                        earthY - greenSize / 2,
                        greenSize,
                        greenSize
                );
            }

            // WINKELANZEIGE
            g2.setColor(Color.WHITE);
            g2.setFont(new Font(
                    "SansSerif", Font.BOLD, (int) (20 * scale)));

            String text = hasAngle
                    ? String.format("Aktueller Winkel: %.1f°", angle)
                    : "Bitte ein Datum abrufen";

            FontMetrics fm = g2.getFontMetrics();

            g2.drawString(
                    text,
                    (width - fm.stringWidth(text)) / 2,
                    height - 15
            );

            g2.dispose();
        }
    }
}
