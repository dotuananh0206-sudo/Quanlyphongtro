package com.tromanager.controller;

import com.tromanager.model.MessageItem;
import com.tromanager.service.MockDataService;
import com.tromanager.ui.IconHelper;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.*;

public class CommunicationController {

    @FXML private StackPane iconAnnounce;
    @FXML private StackPane iconUnread;
    @FXML private StackPane iconRequests;
    @FXML private StackPane iconSatisfaction;

    @FXML private Button btnBroadcast;
    @FXML private TextField txtSearchChat;
    @FXML private VBox chatListContainer;

    @FXML private Label lblChatHeaderInitials;
    @FXML private Label lblChatHeaderName;
    @FXML private Button btnCallTenant;

    @FXML private VBox messagesStreamContainer;
    @FXML private TextField txtMessageInput;
    @FXML private Button btnSendMessage;

    private final MockDataService dataService = MockDataService.getInstance();

    @FXML
    public void initialize() {
        setupIcons();
        renderChatList();
        renderMessagesStream();
        setupActions();
    }

    private void setupIcons() {
        iconAnnounce.getChildren().add(IconHelper.getIcon("chat", 18, "#2563eb"));
        iconUnread.getChildren().add(IconHelper.getIcon("chat", 18, "#d97706"));
        iconRequests.getChildren().add(IconHelper.getIcon("alert", 18, "#dc2626"));
        iconSatisfaction.getChildren().add(IconHelper.getIcon("check", 18, "#059669"));
    }

    private void renderChatList() {
        chatListContainer.getChildren().clear();

        List<String[]> channels = Arrays.asList(
                new String[]{"Nguyễn Văn An", "P.101", "Dạ em đã chuyển khoản rồi ạ!", "09:15", "1"},
                new String[]{"Trần Thị Lan", "P.102", "Vòi sen tắm bị rỉ nước anh ơi", "10:05", "2"},
                new String[]{"Phạm Thị Thùy", "P.202", "Anh ơi em muốn gia hạn thêm 1 năm", "11:30", "0"},
                new String[]{"Vũ Hoàng Long", "P.203", "Tuần này em về quê anh nhé", "Hôm qua", "0"},
                new String[]{"Trịnh Quốc Bảo", "P.301", "Cảm ơn anh đã hỗ trợ!", "24/08", "0"}
        );

        for (String[] ch : channels) {
            HBox item = new HBox(10);
            item.setAlignment(Pos.CENTER_LEFT);
            item.setStyle("-fx-background-color: #f8fafc; -fx-padding: 10 12; -fx-background-radius: 8; -fx-cursor: hand;");

            StackPane av = new StackPane();
            av.setStyle("-fx-background-color: #eff6ff; -fx-background-radius: 50%; -fx-pref-width: 34px; -fx-pref-height: 34px;");
            Label lblIn = new Label(ch[0].substring(0, 1));
            lblIn.setStyle("-fx-font-weight: 800; -fx-text-fill: #2563eb; -fx-font-size: 12px;");
            av.getChildren().add(lblIn);

            VBox info = new VBox(2);
            HBox top = new HBox(4);
            Label lblN = new Label(ch[0]);
            lblN.setStyle("-fx-font-weight: 700; -fx-font-size: 12px; -fx-text-fill: #0f172a;");
            Label lblR = new Label("(" + ch[1] + ")");
            lblR.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748b;");
            top.getChildren().addAll(lblN, lblR);

            Label lblLast = new Label(ch[2]);
            lblLast.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748b; -fx-max-width: 150;");
            info.getChildren().addAll(top, lblLast);

            Pane sp = new Pane();
            HBox.setHgrow(sp, Priority.ALWAYS);

            Label lblT = new Label(ch[3]);
            lblT.setStyle("-fx-font-size: 10px; -fx-text-fill: #94a3b8;");

            item.getChildren().addAll(av, info, sp, lblT);
            item.setOnMouseClicked(e -> {
                lblChatHeaderName.setText(ch[0] + " (" + ch[1] + ")");
                lblChatHeaderInitials.setText(ch[0].substring(0, 1));
            });

            chatListContainer.getChildren().add(item);
        }
    }

    private void renderMessagesStream() {
        messagesStreamContainer.getChildren().clear();
        for (MessageItem msg : dataService.getMessages()) {
            HBox bubbleRow = new HBox();
            bubbleRow.setAlignment(msg.isOwner() ? Pos.CENTER_RIGHT : Pos.CENTER_LEFT);

            VBox bubble = new VBox(3);
            bubble.setMaxWidth(380);

            if (msg.isOwner()) {
                bubble.setStyle("-fx-background-color: #2563eb; -fx-padding: 10 14; -fx-background-radius: 12 12 2 12;");
            } else {
                bubble.setStyle("-fx-background-color: #f1f5f9; -fx-padding: 10 14; -fx-background-radius: 12 12 12 2;");
            }

            Label lblText = new Label(msg.getContent());
            lblText.setWrapText(true);
            lblText.setStyle(msg.isOwner() ? "-fx-text-fill: #ffffff; -fx-font-size: 12px;" : "-fx-text-fill: #1e293b; -fx-font-size: 12px;");

            Label lblTime = new Label(msg.getTime());
            lblTime.setStyle(msg.isOwner() ? "-fx-text-fill: #bfdbfe; -fx-font-size: 9px;" : "-fx-text-fill: #94a3b8; -fx-font-size: 9px;");

            bubble.getChildren().addAll(lblText, lblTime);
            bubbleRow.getChildren().add(bubble);

            messagesStreamContainer.getChildren().add(bubbleRow);
        }
    }

    private void setupActions() {
        btnBroadcast.setOnAction(e -> DialogHelper.showInfo("Thông báo chung", "Gửi tin toàn tòa nhà", "Đã gửi thông báo về lịch chốt điện nước và bảo trì hệ thống tới toàn bộ 48 phòng trọ."));
        btnCallTenant.setOnAction(e -> DialogHelper.showInfo("Gọi điện", "Liên hệ khách thuê", "Đang kết nối cuộc gọi tới số điện thoại của khách thuê..."));
        btnSendMessage.setOnAction(e -> {
            String text = txtMessageInput.getText().trim();
            if (!text.isEmpty()) {
                dataService.getMessages().add(new MessageItem("Chủ nhà trọ", "Admin", text, "Vừa xong", true, false));
                txtMessageInput.clear();
                renderMessagesStream();
            }
        });
        txtMessageInput.setOnAction(e -> btnSendMessage.fire());
    }
}