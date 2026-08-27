package com.tromanager.model;

public class Invoice {
    public enum InvoiceStatus {
        UNPAID("Chưa thanh toán", "badge-red"),
        DUE_SOON("Sắp hạn", "badge-yellow"),
        PAID("Đã thanh toán", "badge-green");

        private final String label;
        private final String styleClass;

        InvoiceStatus(String label, String styleClass) {
            this.label = label;
            this.styleClass = styleClass;
        }

        public String getLabel() { return label; }
        public String getStyleClass() { return styleClass; }
    }

    private String code;
    private String roomName;
    private String tenantName;
    private String monthPeriod; // "Tháng 08/2024"
    private long roomAmount;
    private long electricAmount;
    private long waterAmount;
    private long otherAmount;
    private long amount;
    private String dueDate;
    private InvoiceStatus status;

    public Invoice(String code, String roomName, String tenantName, String monthPeriod, long roomAmount, long electricAmount, long waterAmount, long otherAmount, String dueDate, InvoiceStatus status) {
        this.code = code;
        this.roomName = roomName;
        this.tenantName = tenantName;
        this.monthPeriod = monthPeriod;
        this.roomAmount = roomAmount;
        this.electricAmount = electricAmount;
        this.waterAmount = waterAmount;
        this.otherAmount = otherAmount;
        this.amount = roomAmount + electricAmount + waterAmount + otherAmount;
        this.dueDate = dueDate;
        this.status = status;
    }

    public Invoice(String roomName, String tenantName, long amount, String dueDate, InvoiceStatus status) {
        this("HDN-" + roomName, roomName, tenantName, "Tháng 08/2024", amount - 500000, 350000, 100000, 50000, dueDate, status);
    }

    public String getCode() { return code; }
    public String getRoomName() { return roomName; }
    public String getTenantName() { return tenantName; }
    public String getMonthPeriod() { return monthPeriod; }
    public long getRoomAmount() { return roomAmount; }
    public long getElectricAmount() { return electricAmount; }
    public long getWaterAmount() { return waterAmount; }
    public long getOtherAmount() { return otherAmount; }
    public long getAmount() { return amount; }
    public String getDueDate() { return dueDate; }
    public InvoiceStatus getStatus() { return status; }

    public String getFormattedAmount() {
        return String.format("%,dđ", amount).replace(',', '.');
    }

    public String getFormattedRoomAmount() {
        return String.format("%,dđ", roomAmount).replace(',', '.');
    }

    public String getFormattedElectricAmount() {
        return String.format("%,dđ", electricAmount).replace(',', '.');
    }

    public String getFormattedWaterAmount() {
        return String.format("%,dđ", waterAmount).replace(',', '.');
    }

    public String getFormattedOtherAmount() {
        return String.format("%,dđ", otherAmount).replace(',', '.');
    }
}