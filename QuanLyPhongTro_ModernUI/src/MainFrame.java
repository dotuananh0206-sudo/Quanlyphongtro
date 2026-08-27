package com.qlpt.ui;

import com.qlpt.model.User;
import com.qlpt.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.LinkedHashMap;
import java.util.Map;

public class MainFrame extends JFrame {
    private final User currentUser;
    private DashboardPanel dashboardPanel;
    private RoomPanel roomPanel; private TenantPanel tenantPanel; private ContractPanel contractPanel; private InvoicePanel invoicePanel;
    private ReportPanel reportPanel; private PaymentCalculatorPanel paymentCalculatorPanel; private ExpensePanel expensePanel;
    private CommunicationPanel communicationPanel; private AssetPanel assetPanel; private PropertyPanel propertyPanel; private TaskPanel taskPanel;
    private SettingsPanel settingsPanel; private TransactionPanel transactionPanel; private InvoiceHistoryPanel invoiceHistoryPanel; private AccountPanel accountPanel;
    private JPanel sidebarPanel, contentPanel; private CardLayout cardLayout;
    private final Map<String,JButton> navButtons=new LinkedHashMap<>();
    private String activeNavKey="dashboard"; private JLabel avatar, breadcrumbLabel, pageTitleLabel;
    private static final Color SIDEBAR=Theme.SIDEBAR, SIDEBAR2=new Color(30,41,59), ACTIVE=Theme.PRIMARY;

    public MainFrame(User currentUser){this.currentUser=currentUser; Theme.setup(); initUI();}

    private void initUI(){
        setTitle("Quản lý nhà trọ"); setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(820,600)); setSize(1280,780); setLocationRelativeTo(null);
        JPanel root=new JPanel(new BorderLayout()); root.setBackground(Theme.BG); setContentPane(root);
        sidebarPanel=buildSidebar(); root.add(sidebarPanel,BorderLayout.WEST);
        JPanel main=new JPanel(new BorderLayout()); main.setBackground(Theme.BG); main.add(buildTopBar(),BorderLayout.NORTH);
        cardLayout=new CardLayout(); contentPanel=new JPanel(cardLayout); contentPanel.setBackground(Theme.BG);
        main.add(contentPanel,BorderLayout.CENTER); root.add(main,BorderLayout.CENTER);
        dashboardPanel=new DashboardPanel(this); roomPanel=new RoomPanel(this); tenantPanel=new TenantPanel(this); contractPanel=new ContractPanel(this); invoicePanel=new InvoicePanel(this);
        reportPanel=new ReportPanel(this); paymentCalculatorPanel=new PaymentCalculatorPanel(this); expensePanel=new ExpensePanel(this); communicationPanel=new CommunicationPanel(this); assetPanel=new AssetPanel(this);
        propertyPanel=new PropertyPanel(this); taskPanel=new TaskPanel(this); settingsPanel=new SettingsPanel(this); transactionPanel=new TransactionPanel(this); invoiceHistoryPanel=new InvoiceHistoryPanel(this); accountPanel=new AccountPanel(this);
        addPage("dashboard",dashboardPanel); addPage("rooms",roomPanel); addPage("tenants",tenantPanel); addPage("contracts",contractPanel); addPage("invoices",invoicePanel); addPage("reports",reportPanel);
        addPage("payments",paymentCalculatorPanel); addPage("expenses",expensePanel); addPage("communications",communicationPanel); addPage("transactions",transactionPanel); addPage("tasks",taskPanel); addPage("assets",assetPanel); addPage("properties",propertyPanel); addPage("account",accountPanel); addPage("invoice_history",invoiceHistoryPanel); addPage("settings",settingsPanel);
        showPage("dashboard","Trang chủ");
    }

    private JPanel buildTopBar(){
        JPanel bar=new JPanel(new BorderLayout()); bar.setPreferredSize(new Dimension(0,70)); bar.setBackground(Color.WHITE);
        bar.setBorder(BorderFactory.createMatteBorder(0,0,1,0,Theme.BORDER));
        JButton menu=flatIconButton("menu","Ẩn/hiện thanh điều hướng"); menu.addActionListener(e->toggleSidebar());
        JPanel titleStack=new JPanel(); titleStack.setOpaque(false); titleStack.setLayout(new BoxLayout(titleStack,BoxLayout.Y_AXIS));
        breadcrumbLabel=new JLabel("Dashboard  /  Trang chủ"); breadcrumbLabel.setForeground(Theme.MUTED); breadcrumbLabel.setFont(new Font("Segoe UI",Font.PLAIN,11));
        pageTitleLabel=new JLabel("Trang chủ"); pageTitleLabel.setForeground(Theme.TEXT); pageTitleLabel.setFont(new Font("Segoe UI",Font.BOLD,17));
        titleStack.add(breadcrumbLabel); titleStack.add(Box.createVerticalStrut(3)); titleStack.add(pageTitleLabel);
        JPanel left=new JPanel(new FlowLayout(FlowLayout.LEFT,18,12)); left.setOpaque(false); left.add(menu); left.add(titleStack); bar.add(left,BorderLayout.WEST);

        JPanel right=new JPanel(new FlowLayout(FlowLayout.RIGHT,8,15)); right.setOpaque(false);
        JButton quickAdd=new JButton("Thêm nhanh",UIFx.icon("plus",Color.WHITE)); Theme.styleButton(quickAdd,Theme.PRIMARY,Color.WHITE); quickAdd.setIconTextGap(8); quickAdd.setToolTipText("Mở nhanh màn hình thao tác"); quickAdd.addActionListener(e->showQuickAddMenu(quickAdd)); right.add(quickAdd);
        JTextField search=new JTextField(); Theme.styleInput(search); search.setPreferredSize(new Dimension(220,40));
        search.putClientProperty("JTextField.placeholderText","Tìm kiếm..."); right.add(search);
        JButton bell=flatIconButton("bell","Thông báo"); right.add(badgeButton(bell,"1"));
        JButton theme=flatIconButton("sun","Giao diện"); right.add(theme);
        avatar=new JLabel(initial(currentUser==null?"U":currentUser.getFullName()),SwingConstants.CENTER); avatar.setOpaque(true); avatar.setBackground(Theme.NAVY); avatar.setForeground(Color.WHITE); avatar.setFont(new Font("Segoe UI",Font.BOLD,14)); avatar.setPreferredSize(new Dimension(36,36)); avatar.setBorder(new EmptyBorder(0,0,0,0)); right.add(avatar);
        JLabel name=new JLabel(currentUser==null?"Admin":currentUser.getFullName()); name.setForeground(Theme.TEXT); name.setFont(new Font("Segoe UI",Font.BOLD,13)); right.add(name);
        JButton drop=flatIconButton("chevron","Mở menu tài khoản"); right.add(drop);
        JButton logout=new JButton("Đăng xuất",UIFx.icon("logout",Color.WHITE)); logout.setUI(new BasicButtonUI());
        logout.setForeground(Color.WHITE); logout.setBackground(new Color(195,59,59)); logout.setOpaque(true); logout.setContentAreaFilled(true); logout.setBorderPainted(false); logout.setFont(new Font("Segoe UI",Font.BOLD,14));
        logout.setBorder(new EmptyBorder(10,15,10,15)); logout.setFocusPainted(false); logout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logout.addMouseListener(new MouseAdapter(){ public void mouseEntered(MouseEvent e){ logout.setBackground(new Color(214,76,76)); } public void mouseExited(MouseEvent e){ logout.setBackground(new Color(195,59,59)); } });
        logout.addActionListener(e->logout()); right.add(logout);
        bar.add(right,BorderLayout.EAST); return bar;
    }

    private JButton flatIconButton(String name,String tooltip){JButton b=new JButton(UIFx.icon(name,new Color(51,65,85))); b.setBorderPainted(false); b.setContentAreaFilled(false); b.setFocusPainted(false); b.setPreferredSize(new Dimension(38,38)); b.setToolTipText(tooltip); return b;}
    private JButton badgeButton(JButton base,String n){
        JPanel p=new JPanel(new BorderLayout()); p.setOpaque(false); JLabel badge=new JLabel(n,SwingConstants.CENTER); badge.setOpaque(true); badge.setBackground(new Color(37,103,189)); badge.setForeground(Color.WHITE); badge.setFont(new Font("Segoe UI",Font.BOLD,9)); badge.setPreferredSize(new Dimension(16,16)); badge.setBorder(BorderFactory.createLineBorder(Color.WHITE)); p.add(base,BorderLayout.CENTER); p.add(badge,BorderLayout.EAST);
        JButton b=new JButton(); b.setOpaque(false); b.setContentAreaFilled(false); b.setBorderPainted(false); b.setFocusPainted(false); b.setLayout(new BorderLayout()); b.add(p); b.setPreferredSize(new Dimension(44,38)); b.addActionListener(e->showNotifications()); return b;
    }

    private JPanel buildSidebar(){
        JPanel outer=new JPanel(new BorderLayout()); outer.setPreferredSize(new Dimension(220,0)); outer.setBackground(SIDEBAR);
        JPanel inner=new JPanel(); inner.setBackground(SIDEBAR); inner.setLayout(new BoxLayout(inner,BoxLayout.Y_AXIS)); inner.setBorder(new EmptyBorder(18,10,14,10));
        JLabel brand=new JLabel("QUẢN LÝ NHÀ TRỌ"); brand.setForeground(Color.WHITE); brand.setFont(new Font("Segoe UI",Font.BOLD,16)); brand.setBorder(new EmptyBorder(8,9,24,4)); brand.setAlignmentX(Component.LEFT_ALIGNMENT); inner.add(brand);
        addNav(inner,"dashboard","Trang chủ");
        addNav(inner,"properties","Nhà trọ");
        addNav(inner,"rooms","Phòng");
        addNav(inner,"tenants","Khách thuê");
        addNav(inner,"contracts","Hợp đồng");
        addNav(inner,"invoices","Hóa đơn");
        addNav(inner,"assets","Tài sản");
        addNav(inner,"tasks","Công việc");
        addNav(inner,"communications","Giao tiếp");
        addNav(inner,"reports","Báo cáo");
        addNav(inner,"settings","Cài đặt");
        inner.add(Box.createVerticalGlue());
        JLabel hint=new JLabel("<html><div style='padding:4px 8px;'>Quản lý nhà trọ đơn giản, rõ ràng</div></html>"); hint.setForeground(new Color(148,163,184)); hint.setFont(new Font("Segoe UI",Font.PLAIN,11)); inner.add(hint);
        outer.add(inner,BorderLayout.CENTER); return outer;
    }
    private void addNav(JPanel parent,String key,String title){
        JButton b=new JButton(title,UIFx.icon(key)); b.setHorizontalAlignment(SwingConstants.LEFT); b.setIconTextGap(12); b.setMaximumSize(new Dimension(Integer.MAX_VALUE,40)); b.setPreferredSize(new Dimension(200,40)); b.setForeground(Color.WHITE); b.setBackground(SIDEBAR); b.setFont(new Font("Segoe UI",Font.PLAIN,14)); b.setBorder(new EmptyBorder(8,12,8,7)); b.setBorderPainted(false); b.setContentAreaFilled(true); b.setFocusPainted(false); b.setOpaque(true); b.setUI(new BasicButtonUI()); b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter(){public void mouseEntered(MouseEvent e){if(!key.equals(activeNavKey))b.setBackground(SIDEBAR2);} public void mouseExited(MouseEvent e){if(!key.equals(activeNavKey))b.setBackground(SIDEBAR);}}); b.addActionListener(e->showPage(key,title)); navButtons.put(key,b); parent.add(b);
    }
    private void showQuickAddMenu(Component anchor){
        JPopupMenu menu=new JPopupMenu();
        addQuickItem(menu,"properties","Mở quản lý nhà trọ"); addQuickItem(menu,"room","Mở danh sách phòng"); addQuickItem(menu,"tenant","Mở khách thuê"); addQuickItem(menu,"contract","Mở hợp đồng"); addQuickItem(menu,"invoice","Mở hóa đơn");
        menu.show(anchor,anchor.getWidth()-menu.getPreferredSize().width,anchor.getHeight());
    }
    private void addQuickItem(JPopupMenu menu,String key,String title){
        JMenuItem item=new JMenuItem(title,UIFx.icon(key,Theme.TEXT)); item.setIconTextGap(10); item.addActionListener(e->showPage(key.equals("room")?"rooms":key.equals("tenant")?"tenants":key.equals("contract")?"contracts":key.equals("invoice")?"invoices":"properties",title.replace("Mở ",""))); menu.add(item);
    }
    private void addPage(String key,JPanel p){contentPanel.add(p,key);}
    private void showPage(String key,String title){activeNavKey=key; cardLayout.show(contentPanel,key); for(Map.Entry<String,JButton> e:navButtons.entrySet()){boolean a=e.getKey().equals(key); e.getValue().setBackground(a?ACTIVE:SIDEBAR); e.getValue().setForeground(Color.WHITE);} if(pageTitleLabel!=null)pageTitleLabel.setText(title); if(breadcrumbLabel!=null)breadcrumbLabel.setText("Dashboard  /  "+title); setTitle("Quản lý nhà trọ - "+title);}
    public void showPagePublic(String key,String title){showPage(key,title);} public void showRoomsOfProperty(int propertyId){roomPanel.setPropertyFilter(propertyId);showPage("rooms","Phòng");}
    private void toggleSidebar(){sidebarPanel.setVisible(!sidebarPanel.isVisible()); revalidate();}
    public User getCurrentUser(){return currentUser;}
    public void refreshAll(){if(dashboardPanel!=null)dashboardPanel.refresh(); if(roomPanel!=null)roomPanel.refresh(); if(tenantPanel!=null)tenantPanel.refresh(); if(contractPanel!=null)contractPanel.refresh(); if(invoicePanel!=null)invoicePanel.refresh(); if(reportPanel!=null)reportPanel.refresh(); if(expensePanel!=null)expensePanel.refresh(); if(communicationPanel!=null)communicationPanel.refresh(); if(assetPanel!=null)assetPanel.refresh(); if(propertyPanel!=null)propertyPanel.refresh(); if(transactionPanel!=null)transactionPanel.refresh(); if(invoiceHistoryPanel!=null)invoiceHistoryPanel.refresh(); if(accountPanel!=null)accountPanel.refresh();}
    public void refreshTopBar(){if(avatar!=null)avatar.setText(initial(currentUser==null?"U":currentUser.getFullName()));}
    private String initial(String n){return n==null||n.isBlank()?"U":n.substring(0,1).toUpperCase();}
    private void showNotifications(){JOptionPane.showMessageDialog(this,"Kiểm tra cảnh báo quá hạn tại Trang chủ.","Thông báo",JOptionPane.INFORMATION_MESSAGE);}
    private void logout(){dispose();SwingUtilities.invokeLater(()->new LoginFrame().setVisible(true));}
}
