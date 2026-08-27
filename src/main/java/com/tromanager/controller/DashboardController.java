package com.tromanager.controller;

import com.tromanager.model.*;
import com.tromanager.service.MockDataService;
import com.tromanager.ui.DonutChart;
import com.tromanager.ui.IconHelper;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.List;

public class DashboardController {

    @FXML private StackPane iconTotalRooms;
    @FXML private StackPane iconRentedRooms;
    @FXML private StackPane iconVacantRooms;
    @FXML private StackPane iconMonthlyRevenue;
    @FXML private StackPane iconUnpaidRevenue;

    @FXML private HBox barChartContainer;
    @FXML private StackPane donutChartContainer;

    @FXML private StackPane iconInvoicesHeader;
    @FXML private StackPane iconContractsHeader;
    @FXML private StackPane iconTasksHeader;

    @FXML private VBox invoicesListContainer;
    @FXML private VBox contractsListContainer;
    @FXML private VBox tasksListContainer;

    private final MockDataService dataService = MockDataService.getInstance();

    @FXML
    public void initialize() {
        setupIcons();
        setupBarChart();
        setupDonutChart();
        populateInvoices();
        populateContracts();
        populateTasks();
    }

    private void setupIcons() {
        iconTotalRooms.getChildren().add(IconHelper.getIcon("building", 18, "#2563eb"));
        iconRentedRooms.getChildren().add(IconHelper.getIcon("key", 18, "#059669"));
        iconVacantRooms.getChildren().add(IconHelper.getIcon("lock", 18, "#d97706"));
        iconMonthlyRevenue.getChildren().add(IconHelper.getIcon("money", 18, "#2563eb"));
        iconUnpaidRevenue.getChildren().add(IconHelper.getIcon("alert", 18, "#dc2626"));

        iconInvoicesHeader.getChildren().add(IconHelper.getIcon("document", 18, "#2563eb"));
        iconContractsHeader.getChildren().add(IconHelper.getIcon("shield", 18, "#d97706"));
        iconTasksHeader.getChildren().add(IconHelper.getIcon("check", 18, "#dc2626"));
    }

    private void setupBarChart() {
        barChartContainer.getChildren().clear();
        List<RevenueData> list = dataService.getRevenueData();
        double maxRevenue = 170.0;
        double maxBarHeight = 120.0;

        for (RevenueData item : list) {
            VBox col = new VBox(6);
            col.setAlignment(Pos.BOTTOM_CENTER);

            // Value label
            Label lblVal = new Label(item.getFormattedValue());
            lblVal.setStyle("-fx-font-size: 11px; -fx-font-weight: 700; -fx-text-fill: #1e293b;");

            // Blue bar with rounded top corners
            double barHeight = (item.getRevenueMillions() / maxRevenue) * maxBarHeight;
            StackPane bar = new StackPane();
            bar.setPrefSize(28, barHeight);
            bar.setMinSize(28, barHeight);
            bar.setMaxSize(28, barHeight);
            bar.setStyle("-fx-background-color: #3b82f6; -fx-background-radius: 6 6 0 0; -fx-cursor: hand;");

            bar.setOnMouseEntered(e -> bar.setStyle("-fx-background-color: #2563eb; -fx-background-radius: 6 6 0 0; -fx-cursor: hand;"));
            bar.setOnMouseExited(e -> bar.setStyle("-fx-background-color: #3b82f6; -fx-background-radius: 6 6 0 0; -fx-cursor: hand;"));

            // Month label
            Label lblMonth = new Label(item.getMonth());
            lblMonth.setStyle("-fx-font-size: 11px; -fx-font-weight: 500; -fx-text-fill: #64748b;");

            col.getChildren().addAll(lblVal, bar, lblMonth);
            barChartContainer.getChildren().add(col);
        }
    }

    private void setupDonutChart() {
        DonutChart chart = new DonutChart(dataService.getOccupancyRate() * 100);
        donutChartContainer.getChildren().add(chart);
    }

    private void populateInvoices() {
        invoicesListContainer.getChildren().clear();
        for (Invoice inv : dataService.getInvoices()) {
            HBox row = new HBox(10);
            row.setAlignment(Pos.CENTER_LEFT);
            row.setStyle("-fx-padding: 8 0; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1 0;");

            Label lblRoom = new Label(inv.getRoomName());
            lblRoom.setPrefWidth(48);
            lblRoom.setStyle("-fx-font-weight: 700; -fx-text-fill: #0f172a; -fx-font-size: 12px;");

            Label lblAmount = new Label(inv.getFormattedAmount());
            lblAmount.setPrefWidth(90);
            lblAmount.setStyle("-fx-font-weight: 700; -fx-text-fill: #1e293b; -fx-font-size: 12px;");

            Label lblDue = new Label(inv.getDueDate());
            lblDue.setPrefWidth(80);
            lblDue.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px;");

            Pane spacer = new Pane();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            Label lblBadge = new Label(inv.getStatus().getLabel());
            lblBadge.getStyleClass().add(inv.getStatus().getStyleClass());

            row.getChildren().addAll(lblRoom, lblAmount, lblDue, spacer, lblBadge);
            invoicesListContainer.getChildren().add(row);
        }
    }

    private void populateContracts() {
        contractsListContainer.getChildren().clear();
        for (Contract c : dataService.getContracts()) {
            HBox card = new HBox(10);
            card.setAlignment(Pos.CENTER_LEFT);
            card.setStyle("-fx-padding: 8 0; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1 0;");

            // Room Badge
            Label lblRoom = new Label(c.getRoomName());
            lblRoom.setStyle("-fx-background-color: #eff6ff; -fx-text-fill: #2563eb; -fx-font-weight: 700; -fx-font-size: 11px; -fx-padding: 4 8; -fx-background-radius: 6;");

            VBox info = new VBox(2);
            Label lblName = new Label(c.getTenantName());
            lblName.setStyle("-fx-font-weight: 700; -fx-text-fill: #1e293b; -fx-font-size: 12px;");
            Label lblDate = new Label("Hết hạn: " + c.getExpiryDate());
            lblDate.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px;");
            info.getChildren().addAll(lblName, lblDate);

            Pane spacer = new Pane();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            Label lblDays = new Label(c.getRemainingText());
            lblDays.getStyleClass().add("badge-yellow");

            card.getChildren().addAll(lblRoom, info, spacer, lblDays);
            contractsListContainer.getChildren().add(card);
        }
    }

    private void populateTasks() {
        tasksListContainer.getChildren().clear();
        for (TaskItem task : dataService.getTasks()) {
            HBox row = new HBox(10);
            row.setAlignment(Pos.CENTER_LEFT);
            row.setStyle("-fx-padding: 8 0; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1 0;");

            VBox info = new VBox(2);
            Label lblTitle = new Label(task.getTitle());
            lblTitle.setStyle("-fx-font-weight: 700; -fx-text-fill: #1e293b; -fx-font-size: 12px;");
            Label lblSub = new Label(task.getSubtitle());
            lblSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px;");
            info.getChildren().addAll(lblTitle, lblSub);

            Pane spacer = new Pane();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            Label lblPriority = new Label(task.getPriority().getLabel());
            lblPriority.getStyleClass().add(task.getPriority().getStyleClass());

            row.getChildren().addAll(info, spacer, lblPriority);
            tasksListContainer.getChildren().add(row);
        }
    }
}
