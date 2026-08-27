package com.tromanager.controller;

import com.tromanager.model.Contract;
import com.tromanager.service.MockDataService;
import com.tromanager.ui.IconHelper;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.*;

public class ContractsController {

    @FXML private StackPane iconActiveContracts;
    @FXML private StackPane iconExpiringContracts;
    @FXML private StackPane iconExpiredContracts;
    @FXML private StackPane iconNewContracts;

    @FXML private TextField txtSearchContract;
    @FXML private ComboBox<String> cbContractFilter;
    @FXML private Button btnAddContract;

    @FXML private VBox contractsListContainer;

    // Details Panel
    @FXML private VBox contractDetailsPanel;
    @FXML private Label lblDetailCode;
    @FXML private Label lblDetailRoom;
    @FXML private Label lblDetailStatus;
    @FXML private Label lblDetailTenant;
    @FXML private Label lblDetailPhone;
    @FXML private Label lblDetailPeriod;
    @FXML private Label lblDetailRentPrice;
    @FXML private Label lblDetailDeposit;
    @FXML private Label lblDetailRemaining;

    @FXML private Button btnRenewContract;
    @FXML private Button btnPrintContract;
    @FXML private Button btnTerminateContract;

    private final MockDataService dataService = MockDataService.getInstance();
    private Contract selectedContract;
    private final Map<Contract, HBox> rowMap = new HashMap<>();

    @FXML
    public void initialize() {
        setupIcons();
        setupFilter();
        renderContractsList(dataService.getContracts());
        setupActions();
    }

    private void setupIcons() {
        iconActiveContracts.getChildren().add(IconHelper.getIcon("contract", 18, "#059669"));
        iconExpiringContracts.getChildren().add(IconHelper.getIcon("shield", 18, "#d97706"));
        iconExpiredContracts.getChildren().add(IconHelper.getIcon("alert", 18, "#dc2626"));
        iconNewContracts.getChildren().add(IconHelper.getIcon("plus", 18, "#2563eb"));
    }

    private void setupFilter() {
        cbContractFilter.getItems().addAll("Tất cả hợp đồng", "Đang hiệu lực", "Sắp hết hạn (< 30 ngày)");
        cbContractFilter.setValue("Tất cả hợp đồng");

        cbContractFilter.setOnAction(e -> applyFilter());
        txtSearchContract.textProperty().addListener((obs, oldV, newV) -> applyFilter());
    }

    private void applyFilter() {
        String q = txtSearchContract.getText().trim().toLowerCase();
        String filter = cbContractFilter.getValue();

        List<Contract> filtered = new ArrayList<>();
        for (Contract c : dataService.getContracts()) {
            boolean matchText = q.isEmpty() || c.getCode().toLowerCase().contains(q) || c.getTenantName().toLowerCase().contains(q) || c.getRoomName().toLowerCase().contains(q);
            boolean matchFilter = filter.equals("Tất cả hợp đồng") ||
                    (filter.equals("Đang hiệu lực") && c.getStatus() == Contract.Status.ACTIVE) ||
                    (filter.equals("Sắp hết hạn (< 30 ngày)") && c.getStatus() == Contract.Status.EXPIRING);

            if (matchText && matchFilter) {
                filtered.add(c);
            }
        }
        renderContractsList(filtered);
    }

    private void renderContractsList(List<Contract> list) {
        contractsListContainer.getChildren().clear();
        rowMap.clear();

        for (Contract c : list) {
            HBox card = new HBox(14);
            card.setAlignment(Pos.CENTER_LEFT);
            card.getStyleClass().add("card");
            card.setStyle("-fx-padding: 12 16; -fx-cursor: hand;");

            // Contract badge
            Label lblCodeBadge = new Label(c.getCode());
            lblCodeBadge.setStyle("-fx-background-color: #eff6ff; -fx-text-fill: #2563eb; -fx-font-weight: 800; -fx-font-size: 11px; -fx-padding: 6 10; -fx-background-radius: 6;");

            VBox info = new VBox(2);
            HBox titleRow = new HBox(8);
            titleRow.setAlignment(Pos.CENTER_LEFT);

            Label lblTitle = new Label(c.getTenantName() + " (" + c.getRoomName() + ")");
            lblTitle.setStyle("-fx-font-size: 13px; -fx-font-weight: 700; -fx-text-fill: #0f172a;");
            titleRow.getChildren().add(lblTitle);

            Label lblSub = new Label("Thời hạn: " + c.getPeriod() + "  •  Tiền thuê: " + c.getFormattedRentPrice() + "/tháng  •  Cọc: " + c.getFormattedDeposit());
            lblSub.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748b;");
            info.getChildren().addAll(titleRow, lblSub);

            Pane spacer = new Pane();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            Label lblRemaining = new Label(c.getRemainingText());
            lblRemaining.getStyleClass().add(c.getStatus().getStyleClass());

            card.getChildren().addAll(lblCodeBadge, info, spacer, lblRemaining);
            card.setOnMouseClicked(e -> selectContract(c));

            rowMap.put(c, card);
            contractsListContainer.getChildren().add(card);
        }

        if (!list.isEmpty()) {
            selectContract(list.get(0));
        }
    }

    private void selectContract(Contract c) {
        this.selectedContract = c;

        for (Map.Entry<Contract, HBox> entry : rowMap.entrySet()) {
            entry.getValue().setStyle("-fx-padding: 12 16; -fx-cursor: hand; -fx-background-color: white; -fx-border-color: #f1f5f9; -fx-border-radius: 12;");
        }
        if (rowMap.containsKey(c)) {
            rowMap.get(c).setStyle("-fx-padding: 12 16; -fx-cursor: hand; -fx-background-color: white; -fx-border-color: #2563eb; -fx-border-width: 1.8; -fx-border-radius: 12;");
        }

        lblDetailCode.setText(c.getCode());
        lblDetailRoom.setText("Phòng " + c.getRoomName() + " - Khu trọ Hòa Bình");
        lblDetailTenant.setText(c.getTenantName());
        lblDetailPhone.setText(c.getPhone());
        lblDetailPeriod.setText(c.getPeriod());
        lblDetailRentPrice.setText(c.getFormattedRentPrice() + "/tháng");
        lblDetailDeposit.setText(c.getFormattedDeposit());
        lblDetailRemaining.setText(c.getRemainingText());

        lblDetailStatus.setText("●  " + c.getStatus().getLabel());
        lblDetailStatus.getStyleClass().clear();
        lblDetailStatus.getStyleClass().add(c.getStatus().getStyleClass());
    }

    private void setupActions() {
        btnAddContract.setOnAction(e -> DialogHelper.showInfo("Tạo hợp đồng", "Lập hợp đồng mới", "Đã mở mẫu lập hợp đồng cho thuê phòng mới với các điều khoản chuẩn hóa."));
        btnRenewContract.setOnAction(e -> {
            if (selectedContract != null) {
                DialogHelper.showInfo("Gia hạn", "Gia hạn hợp đồng " + selectedContract.getCode(), "Gia hạn thêm 12 tháng cho khách thuê " + selectedContract.getTenantName() + " (" + selectedContract.getRoomName() + ")");
            }
        });
        btnPrintContract.setOnAction(e -> {
            if (selectedContract != null) {
                DialogHelper.showInfo("In ấn", "Xuất PDF hợp đồng", "Đã xuất file PDF hợp đồng thuê nhà theo mẫu pháp lý chuẩn!");
            }
        });
        btnTerminateContract.setOnAction(e -> {
            if (selectedContract != null) {
                DialogHelper.showInfo("Thanh lý", "Thanh lý hợp đồng " + selectedContract.getCode(), "Xác nhận kết thúc hợp đồng trước hoặc đúng thời hạn.");
            }
        });
    }
}