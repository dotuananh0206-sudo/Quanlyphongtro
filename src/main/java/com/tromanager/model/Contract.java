package com.tromanager.model;

public class Contract {
    public enum Status {
        ACTIVE("Đang hiệu lực", "badge-green"),
        EXPIRING("Sắp hết hạn", "badge-yellow"),
        EXPIRED("Đã hết hạn", "badge-red");

        private final String label;
        private final String styleClass;

        Status(String label, String styleClass) {
            this.label = label;
            this.styleClass = styleClass;
        }

        public String getLabel() { return label; }
        public String getStyleClass() { return styleClass; }
    }

    private String code;
    private String roomName;
    private String tenantName;
    private String phone;
    private String startDate;
    private String expiryDate;
    private long rentPrice;
    private long deposit;
    private int remainingDays;
    private Status status;

    public Contract(String code, String roomName, String tenantName, String phone, String startDate, String expiryDate, long rentPrice, long deposit, int remainingDays, Status status) {
        this.code = code;
        this.roomName = roomName;
        this.tenantName = tenantName;
        this.phone = phone;
        this.startDate = startDate;
        this.expiryDate = expiryDate;
        this.rentPrice = rentPrice;
        this.deposit = deposit;
        this.remainingDays = remainingDays;
        this.status = status;
    }

    public Contract(String roomName, String tenantName, String expiryDate, int remainingDays) {
        this("HD-" + roomName, roomName, tenantName, "0912 345 678", "01/01/2024", expiryDate, 3500000L, 3500000L, remainingDays, Status.EXPIRING);
    }

    public String getCode() { return code; }
    public String getRoomName() { return roomName; }
    public String getTenantName() { return tenantName; }
    public String getPhone() { return phone; }
    public String getStartDate() { return startDate; }
    public String getExpiryDate() { return expiryDate; }
    public long getRentPrice() { return rentPrice; }
    public long getDeposit() { return deposit; }
    public int getRemainingDays() { return remainingDays; }
    public Status getStatus() { return status; }

    public String getFormattedRentPrice() {
        return String.format("%,dđ", rentPrice).replace(',', '.');
    }

    public String getFormattedDeposit() {
        return String.format("%,dđ", deposit).replace(',', '.');
    }

    public String getRemainingText() {
        return "Còn " + remainingDays + " ngày";
    }

    public String getPeriod() {
        return startDate + " - " + expiryDate;
    }
}