package org.example.model;

public class Motor {

    public double calculateAngle(VectorResult earth) {
        double angle = Math.atan2(earth.getY(), earth.getX());
        angle = Math.toDegrees(angle);
        if (angle < 0) angle += 360;
        angle = (angle - 180 + 360) % 360;
        return angle;
    }

    public String buildAngleCommand(double angle) {
        return "W" + (int) angle;
    }
}
