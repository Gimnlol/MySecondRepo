package com.sibsutis.devices;

import com.sibsutis.Printable;

public abstract class Device implements Printable {
    protected int id;
    protected Integer price;
    protected String ip;
    
    public Device(int id, Integer price, String ip) {
        this.id = id;
        this.price = price;
        this.ip = ip;
    }
    
    public int getId() {
        return id;
    }
    
    public Integer getPrice() {
        return price;
    }
    
    public String getIp() {
        return ip;
    }
    
    @Override
    public String print() {
        return "Device id: " + id + ", price: " + price + ", ip: " + ip + ", type: " + getDeviceType();
    }
    
    public abstract String getDeviceType();
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Device other = (Device) obj;
        return id == other.id;
    }
    
    @Override
    public int hashCode() {
        return id;
    }
}