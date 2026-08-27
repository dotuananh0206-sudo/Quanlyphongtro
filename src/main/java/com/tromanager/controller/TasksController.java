package com.tromanager.controller;

import com.tromanager.model.TaskItem;
import com.tromanager.service.MockDataService;
import com.tromanager.ui.IconHelper;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.*;

public class TasksController {

    @FXML private StackPane iconTodo;
    @FXML private StackPane iconInProgress;
    @FXML private StackPane iconDone;
    @FXML private StackPane iconEmergency;

    @FXML private TextField txtSearchTask;
    @FXML private ComboBox<String> cbPriorityFilter;
    @FXML private Button btnAddTask;

    @FXML private VBox colTodoContainer;
    @FXML private VBox colInProgressContainer;
    @FXML private VBox colDoneContainer;

    private final MockDataService dataService = MockDataService.getInstance();

    @FXML
    public void initialize() {
        setupIcons();
        setupFilter();
        renderKanban();
        setupActions();
    }

    private void setupIcons() {
        iconTodo.getChildren().add(IconHelper.getIcon("task", 18, "#2563eb"));
        iconInProgress.getChildren().add(IconHelper.getIcon("task", 18, "#d97706"));
        iconDone.getChildren().add(IconHelper.getIcon("check", 18, "#059669"));
        iconEmergency.getChildren().add(IconHelper.getIcon("alert", 18, "#dc2626"));
    }

    private void setupFilter() {
        cbPriorityFilter.getItems().addAll("Tất cả mức độ", "Khẩn cấp", "Cao", "Trung bình");
        cbPriorityFilter.setValue("Tất cả mức độ");

        cbPriorityFilter.setOnAction(e -> renderKanban());
        txtSearchTask.textProperty().addListener((obs, oldV, newV) -> renderKanban());
    }

    private void renderKanban() {
        colTodoContainer.getChildren().clear();
        colInProgressContainer.getChildren().clear();
        colDoneContainer.getChildren().clear();

        String q = txtSearchTask.getText().trim().toLowerCase();
        String priority = cbPriorityFilter.getValue();

        List<TaskItem> allTasks = dataService.getTasks();

        // Sample tasks for the 3 columns
        List<TaskItem> todoList = Arrays.asList(
                new TaskItem("Sửa vòi nước nhà vệ sinh rò rỉ", "Phòng 102", "Hạn: Hôm nay", TaskItem.Priority.EMERGENCY),
                new TaskItem("Bàn giao chìa khóa & kiểm tra phòng", "Phòng trống 108", "Hạn: Ngày mai", TaskItem.Priority.MEDIUM),
                new TaskItem("Chốt số công tơ điện nước cuối tháng", "Toàn bộ 48 phòng", "Hạn: 30/08", TaskItem.Priority.HIGH)
        );

        List<TaskItem> inProgressList = Arrays.asList(
                new TaskItem("Kiểm tra bảo dưỡng điều hòa hỏng", "Phòng 305", "Đang sửa chữa", TaskItem.Priority.HIGH),
                new TaskItem("Thay bóng đèn hành lang tầng 2", "Khu vực chung", "Đang thực hiện", TaskItem.Priority.MEDIUM)
        );

        List<TaskItem> doneList = Arrays.asList(
                new TaskItem("Xịt khử khuẩn & dọn hành lang", "Tầng 1 - 3", "Hoàn thành hôm qua", TaskItem.Priority.MEDIUM),
                new TaskItem("Sửa khóa cửa phòng P.204", "Phòng 204", "Hoàn thành 24/08", TaskItem.Priority.HIGH),
                new TaskItem("Bảo dưỡng máy bơm nước tổng", "Tầng mái", "Hoàn thành 22/08", TaskItem.Priority.MEDIUM)
        );

        populateColumn(colTodoContainer, todoList, q, priority, "Bắt đầu xử lý");
        populateColumn(colInProgressContainer, inProgressList, q, priority, "Đánh dấu xong");
        populateColumn(colDoneContainer, doneList, q, priority, "Xem chi tiết");
    }

    private void populateColumn(VBox container, List<TaskItem> list, String q, String priorityFilter, String actionLabel) {
        for (TaskItem task : list) {
            boolean matchText = q.isEmpty() || task.getTitle().toLowerCase().contains(q) || task.getLocation().toLowerCase().contains(q);
            boolean matchPriority = priorityFilter.equals("Tất cả mức độ") || task.getPriority().getLabel().equalsIgnoreCase(priorityFilter);

            if (!matchText || !matchPriority) continue;

            VBox card = new VBox(8);
            card.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 12;");

            HBox top = new HBox(6);
            top.setAlignment(Pos.CENTER_LEFT);
            Label lblPriority = new Label(task.getPriority().getLabel());
            lblPriority.getStyleClass().add(task.getPriority().getStyleClass());
            Pane sp = new Pane();
            HBox.setHgrow(sp, Priority.ALWAYS);
            Label lblTime = new Label(task.getTime());
            lblTime.setStyle("-fx-font-size: 10px; -fx-text-fill: #94a3b8;");
            top.getChildren().addAll(lblPriority, sp, lblTime);

            Label lblTitle = new Label(task.getTitle());
            lblTitle.setStyle("-fx-font-size: 12px; -fx-font-weight: 700; -fx-text-fill: #0f172a; -fx-wrap-text: true;");

            Label lblLoc = new Label("📍 " + task.getLocation());
            lblLoc.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748b;");

            Button btnAction = new Button(actionLabel);
            btnAction.setMaxWidth(Double.MAX_VALUE);
            btnAction.setStyle("-fx-background-color: #eff6ff; -fx-text-fill: #2563eb; -fx-font-size: 11px; -fx-font-weight: 600; -fx-padding: 5 10; -fx-background-radius: 6; -fx-cursor: hand;");
            btnAction.setOnAction(e -> DialogHelper.showInfo("Công việc", task.getTitle(), "Đã cập nhật tiến độ công việc tại " + task.getLocation()));

            card.getChildren().addAll(top, lblTitle, lblLoc, btnAction);
            container.getChildren().add(card);
        }
    }

    private void setupActions() {
        btnAddTask.setOnAction(e -> DialogHelper.showInfo("Thêm công việc", "Giao việc mới", "Đã mở mẫu lập nhiệm vụ sửa chữa, bảo dưỡng và chỉ định nhân viên xử lý."));
    }
}