package org.firstinspires.ftc.teamcode.BioBuzz;

public class Vector2 {
    private double x;
    private double y;

    public Vector2(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void Set(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double GetX() {
        return x;
    }

    public double GetY() {
        return y;
    }

    public void AddVector(Vector2 other) {
        this.x += other.x;
        this.y += other.y;
    }

    public void AddScalar(double scalar) {
        this.x += scalar;
        this.y += scalar;
    }

    public void SubtractVector(Vector2 other) {
        this.x -= other.x;
        this.y -= other.y;
    }

    public void SubtractScalar(double scalar) {
        this.x -= scalar;
        this.y -= scalar;
    }

    public void MultiplyVector(Vector2 other) {
        this.x *= other.x;
        this.y *= other.y;
    }

    public void MultiplyScalar(double scalar) {
        this.x *= scalar;
        this.y *= scalar;
    }

    public void DivideVector(Vector2 other) {
        this.x /= other.x;
        this.y /= other.y;
    }

    public void DivideScalar(double scalar) {
        this.x /= scalar;
        this.y /= scalar;
    }

    public void Unit() {
        double mag = this.Magnitude();
        if (mag == 0) {
            return;
        }
        this.x /= mag;
        this.y /= mag;
    }

    public double Magnitude() {
        return Math.sqrt(x * x + y * y);
    }

    public double DistanceTo(Vector2 other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public Vector2 Rotate(double theta) {
        return new Vector2(
                x * Math.cos(theta) - y * Math.sin(theta),
                x * Math.sin(theta) + y * Math.cos(theta)
        );
    }
}
