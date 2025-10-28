package com.pluralsight;

public class Vehicle {
    protected String engine;
    protected String gas;
    protected String operator;
    protected String speed;
    protected int vin;


    public String getEngine() {
        return engine;
    }

    public void setEngine(String engine) {
        this.engine = engine;
    }

    public String getGas() {
        return gas;
    }

    public void setGas(String gas) {
        this.gas = gas;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getSpeed() {
        return speed;
    }

    public void setSpeed(String speed) {
        this.speed = speed;
    }

    public int getVin() {
        return vin;
    }

    public void setVin(int vin) {
        this.vin = vin;
    }

    public Vehicle(String engine, String gas, String operator, String speed, int vin){
        this.engine = engine;
        this.gas = gas;
        this.operator = operator;
        this.speed = speed;
        this.vin = vin;
    }
}
