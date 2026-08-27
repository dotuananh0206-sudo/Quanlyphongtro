package com.tromanager.model;

public class Asset {
    public enum AssetStatus {
        GOOD("Hoạt động tốt", "badge-green"),
        MAINTENANCE("Cần bảo trì", "badge-yellow"),
        BROKEN("Hỏng / Cần thay", "badge-red");

        private final String label;
        private final String styleClass;

        AssetStatus(String label, String styleClass) {
            this.label = label;
            this.styleClass = styleClass;
        }

        public String getLabel() { return label; }
        public String getStyleClass() { return styleClass; }
    }

    private String code;
    private String name;
    private String roomName;
    private String category;
    private int quantity;
    private long value;
    private String installDate;
    private AssetStatus status;

    public Asset(String code, String name, String roomName, String category, int quantity, long value, String installDate, AssetStatus status) {
        this.code = code;
        this.name = name;
        this.roomName = roomName;
        this.category = category;
        this.quantity = quantity;
        this.value = value;
        this.installDate = installDate;
        this.status = status;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public String getRoomName() { return roomName; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public long getValue() { return value; }
    public String getInstallDate() { return installDate; }
    public AssetStatus getStatus() { return status; }

    public String getFormattedValue() {
        return String.format("%,dđ", value).replace(',', '.');
    }
}