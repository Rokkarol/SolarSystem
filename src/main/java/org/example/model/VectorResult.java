package org.example.model;

public class VectorResult {

    private final int id;
    private final double x;
    private final double y;
    private final double z;

    public VectorResult(int id, double x, double y, double z) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public int getId() { return id; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }

    @Override
    public String toString() {
        return "ID=" + id + "  X=" + x + "  Y=" + y + "  Z=" + z;
    }
}
