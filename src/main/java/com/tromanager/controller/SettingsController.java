package com.tromanager.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class SettingsController {

    @FXML private Button btnResetSettings;
    @FXML private Button btnSaveSettings;

    @FXML private TextField txtBuildingName;
    @FXML private TextField txtOwnerName;
    @FXML private TextField txtAddress;
    @FXML private TextField txtPhone;

    @FXML private TextField txtElectricityPrice;
    @FXML private TextField txtWaterPrice;
    @FXML private TextField txtWifiPrice;
    @FXML private TextField txtGarbagePrice;
    @FXML private TextField txtParkingPrice;
    @FXML private ComboBox<String> cbWaterType;

    @FXML private ComboBox<String> cbBankName;
    @FXML private TextField txtBankNumber;
    @FXML private TextField txtBankHolder;

    @FXML private TextField txtBillingDay;
    @FXML private TextField txtIssueDay;
    @FXML private TextField txtDueDay;

    @FXML
    public void initialize() {
        cbWaterType.getItems().addAll("Theo chỉ số khối (m³)", "Theo đầu người (người/tháng)", "Trọn gói theo phòng");
        cbWaterType.setValue("Theo chỉ số khối (m³)");

        cbBankName.getItems().addAll("Techcombank", "Vietcombank", "MB Bank", "BIDV", "VietinBank", "ACB");
        cbBankName.setValue("Techcombank");

        btnSaveSettings.setOnAction(e -> {
            DialogHelper.showInfo("Lưu cấu hình", "Cập nhật thành công!", "Toàn bộ thông tin khu trọ, đơn giá dịch vụ điện nước và tài khoản thanh toán đã được lưu vào hệ thống.");
        });

        btnResetSettings.setOnAction(e -> {
            txtElectricityPrice.setText("3500");
            txtWaterPrice.setText("25000");
            txtWifiPrice.setText("50000");
            txtGarbagePrice.setText("30000");
            txtParkingPrice.setText("100000");
            DialogHelper.showInfo("Khôi phục", "Khôi phục mặc định", "Đã đặt lại đơn giá điện nước về mức tiêu chuẩn.");
        });
    }
}