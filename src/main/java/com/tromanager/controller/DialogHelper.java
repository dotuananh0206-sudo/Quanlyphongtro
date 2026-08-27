package com.tromanager.controller;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class DialogHelper {

    public static void showInfo(String title, String header, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(message);
        styleDialog(alert);
        alert.showAndWait();
    }

    public static void showAddQuickDialog() {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Thêm Nhanh Mới");
        dialog.setHeaderText("Chọn thao tác bạn muốn thêm nhanh vào hệ thống:");
        dialog.initModality(Modality.APPLICATION_MODAL);

        VBox content = new VBox(12);
        content.setPadding(new Insets(20));

        Button btnAddRoom = new Button("🏢 Thêm Phòng / Tầng mới");
        btnAddRoom.setMaxWidth(Double.MAX_VALUE);
        btnAddRoom.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #1e293b; -fx-padding: 10 16; -fx-font-weight: 600; -fx-background-radius: 8;");
        btnAddRoom.setOnAction(e -> {
            dialog.close();
            showInfo("Thêm Phòng", "Thành công", "Đã mở chức năng thêm phòng mới vào danh sách!");
        });

        Button btnAddTenant = new Button("👤 Thêm Khách Thuê mới");
        btnAddTenant.setMaxWidth(Double.MAX_VALUE);
        btnAddTenant.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #1e293b; -fx-padding: 10 16; -fx-font-weight: 600; -fx-background-radius: 8;");
        btnAddTenant.setOnAction(e -> {
            dialog.close();
            showInfo("Thêm Khách Thuê", "Thành công", "Đã mở biểu mẫu tiếp nhận thông tin khách thuê mới!");
        });

        Button btnAddContract = new Button("📝 Lập Hợp Đồng mới");
        btnAddContract.setMaxWidth(Double.MAX_VALUE);
        btnAddContract.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #1e293b; -fx-padding: 10 16; -fx-font-weight: 600; -fx-background-radius: 8;");
        btnAddContract.setOnAction(e -> {
            dialog.close();
            showInfo("Lập Hợp Đồng", "Thành công", "Đã tạo bản nháp hợp đồng thuê phòng!");
        });

        Button btnAddInvoice = new Button("💵 Tạo Hóa Đơn thu tiền");
        btnAddInvoice.setMaxWidth(Double.MAX_VALUE);
        btnAddInvoice.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #1e293b; -fx-padding: 10 16; -fx-font-weight: 600; -fx-background-radius: 8;");
        btnAddInvoice.setOnAction(e -> {
            dialog.close();
            showInfo("Tạo Hóa Đơn", "Thành công", "Đã mở giao diện lập hóa đơn dịch vụ tháng này!");
        });

        content.getChildren().addAll(btnAddRoom, btnAddTenant, btnAddContract, btnAddInvoice);
        dialog.getDialogPane().setContent(content);
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
        styleDialog(dialog);
        dialog.showAndWait();
    }

    public static void showAddRoomDialog() {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Thêm Phòng Mới");
        dialog.setHeaderText("Nhập thông tin phòng trọ cần thêm vào hệ thống:");
        dialog.initModality(Modality.APPLICATION_MODAL);

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        grid.setPadding(new Insets(20));

        TextField txtRoomName = new TextField();
        txtRoomName.setPromptText("VD: P.401");

        ComboBox<String> cbFloor = new ComboBox<>();
        cbFloor.getItems().addAll("Tầng 1", "Tầng 2", "Tầng 3", "Tầng 4");
        cbFloor.setValue("Tầng 1");

        TextField txtPrice = new TextField("3500000");
        txtPrice.setPromptText("Giá thuê hàng tháng (VNĐ)");

        TextField txtArea = new TextField("25");
        txtArea.setPromptText("Diện tích (m²)");

        grid.add(new Label("Mã / Tên phòng:"), 0, 0);
        grid.add(txtRoomName, 1, 0);
        grid.add(new Label("Tầng:"), 0, 1);
        grid.add(cbFloor, 1, 1);
        grid.add(new Label("Giá thuê (VNĐ):"), 0, 2);
        grid.add(txtPrice, 1, 2);
        grid.add(new Label("Diện tích (m²):"), 0, 3);
        grid.add(txtArea, 1, 3);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        styleDialog(dialog);

        dialog.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                String room = txtRoomName.getText().trim().isEmpty() ? "Phòng mới" : txtRoomName.getText().trim();
                showInfo("Thông báo", "Thêm thành công!", "Phòng " + room + " đã được thêm vào hệ thống quản lý.");
            }
        });
    }

    private static void styleDialog(Dialog<?> dialog) {
        DialogPane pane = dialog.getDialogPane();
        pane.setStyle("-fx-font-family: 'Segoe UI', system-ui, sans-serif; -fx-font-size: 13px; -fx-background-color: white;");
    }
}
