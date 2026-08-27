package com.tromanager.model;

public class Tenant {
    private String id;
    private String name;
    private String phone;
    private String roomName;
    private String idCard; // CCCD
    private String hometown;
    private String startDate;
    private long deposit;
    private boolean tempReg; // Đăng ký tạm trú

    public Tenant(String id, String name, String phone, String roomName, String idCard, String hometown, String startDate, long deposit, boolean tempReg) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.roomName = roomName;
        this.idCard = idCard;
        this.hometown = hometown;
        this.startDate = startDate;
        this.deposit = deposit;
        this.tempReg = tempReg;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getRoomName() { return roomName; }
    public String getIdCard() { return idCard; }
    public String getHometown() { return hometown; }
    public String getStartDate() { return startDate; }
    public long getDeposit() { return deposit; }
    public boolean isTempReg() { return tempReg; }

    public String getFormattedDeposit() {
        return String.format("%,dđ", deposit).replace(',', '.');
    }

    public String getTempRegStatus() {
        return tempReg ? "Đã đăng ký" : "Chưa đăng ký";
    }

    public String getTempRegBadgeClass() {
        return tempReg ? "badge-green" : "badge-red";
    }
}