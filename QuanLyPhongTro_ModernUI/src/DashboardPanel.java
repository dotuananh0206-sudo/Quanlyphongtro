package com.qlpt.ui;

import com.qlpt.data.DataManager;
import com.qlpt.model.*;
import com.qlpt.util.Theme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class DashboardPanel extends JPanel {
    private final MainFrame mainFrame; private final DataManager dm; private JPanel cardsPanel; private DefaultTableModel expiringModel, unpaidModel, alertModel;
    private static final Color BG=Theme.BG, TEXT=Theme.TEXT, MUTED=Theme.MUTED;
    private static final DateTimeFormatter DF=DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public DashboardPanel(MainFrame f){mainFrame=f;dm=DataManager.getInstance();setBackground(BG);setLayout(new BorderLayout());setBorder(new EmptyBorder(18,18,20,18));add(buildWelcome(),BorderLayout.NORTH);add(buildBody(),BorderLayout.CENTER);refresh();}
    private JPanel buildWelcome(){JPanel p=new JPanel(new BorderLayout());p.setOpaque(false);p.setBorder(new EmptyBorder(0,0,14,0));JPanel left=new JPanel();left.setOpaque(false);left.setLayout(new BoxLayout(left,BoxLayout.Y_AXIS));JLabel t=new JLabel("Trang chủ");t.setForeground(TEXT);t.setFont(new Font("Segoe UI",Font.BOLD,26));JLabel s=new JLabel("Tổng quan hoạt động và tình trạng phòng trọ của bạn");s.setForeground(MUTED);s.setFont(new Font("Segoe UI",Font.PLAIN,14));left.add(t);left.add(Box.createVerticalStrut(3));left.add(s);JLabel date=new JLabel(LocalDate.now().format(DF),UIFx.icon("calendar",Theme.MUTED),SwingConstants.LEFT);date.setIconTextGap(7);date.setForeground(TEXT);date.setFont(new Font("Segoe UI",Font.PLAIN,13));p.add(left,BorderLayout.WEST);p.add(date,BorderLayout.EAST);return p;}
    private JPanel buildBody(){JPanel root=new JPanel(new BorderLayout(0,14));root.setOpaque(false);cardsPanel=new ResponsiveGrid(4,14,14);cardsPanel.setOpaque(false);root.add(cardsPanel,BorderLayout.NORTH);JPanel tables=new ResponsiveGrid(3,14,14);tables.setOpaque(false);tables.add(buildExpiringPanel());tables.add(buildUnpaidPanel());tables.add(buildAlertPanel());root.add(tables,BorderLayout.CENTER);return root;}
    private JPanel card(String iconKey,String value,String title,String sub,Color accent){JPanel c=new RoundedPanel(Color.WHITE,14);c.setBorder(new EmptyBorder(12,14,12,14));c.setLayout(new BorderLayout(12,0));JPanel ic=new RoundedPanel(new Color(accent.getRed(),accent.getGreen(),accent.getBlue(),38),11);ic.setPreferredSize(new Dimension(56,58));ic.setLayout(new GridBagLayout());JLabel il=new JLabel(UIFx.icon(iconKey,accent));ic.add(il);JPanel tx=new JPanel();tx.setOpaque(false);tx.setLayout(new BoxLayout(tx,BoxLayout.Y_AXIS));JLabel v=new JLabel(value);v.setForeground(TEXT);v.setFont(new Font("Segoe UI",Font.BOLD,24));JLabel ti=new JLabel(title);ti.setForeground(TEXT);ti.setFont(new Font("Segoe UI",Font.BOLD,13));JLabel su=new JLabel(sub);su.setForeground(MUTED);su.setFont(new Font("Segoe UI",Font.PLAIN,11));tx.add(v);tx.add(Box.createVerticalStrut(1));tx.add(ti);tx.add(su);c.add(ic,BorderLayout.WEST);c.add(tx,BorderLayout.CENTER);return c;}
    private JPanel sectionCard(String title,String hint,DefaultTableModel model){JPanel p=new RoundedPanel(Color.WHITE,12);p.setLayout(new BorderLayout());p.setBorder(new EmptyBorder(10,12,12,12));JPanel head=new JPanel(new BorderLayout());head.setOpaque(false);JLabel t=new JLabel(title);t.setForeground(TEXT);t.setFont(new Font("Segoe UI",Font.BOLD,16));JLabel h=new JLabel(hint);h.setForeground(MUTED);h.setFont(new Font("Segoe UI",Font.PLAIN,11));head.add(t,BorderLayout.WEST);head.add(h,BorderLayout.EAST);p.add(head,BorderLayout.NORTH);JTable table=new JTable(model);Theme.styleTable(table);table.setRowHeight(31);table.setFont(new Font("Segoe UI",Font.PLAIN,13));table.setIntercellSpacing(new Dimension(0,1));table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);DefaultTableCellRenderer cr=new DefaultTableCellRenderer(){public Component getTableCellRendererComponent(JTable t,Object v,boolean s,boolean f,int r,int c){JLabel l=(JLabel)super.getTableCellRendererComponent(t,v,s,f,r,c);l.setBorder(new EmptyBorder(0,8,0,8));l.setHorizontalAlignment(c==2?SwingConstants.RIGHT:SwingConstants.LEFT);l.setBackground(r%2==0?Color.WHITE:new Color(249,250,251));l.setForeground(TEXT);return l;}};table.setDefaultRenderer(Object.class,cr);JScrollPane sp=new JScrollPane(table);sp.setBorder(BorderFactory.createEmptyBorder(8,0,0,0));sp.getViewport().setBackground(Color.WHITE);p.add(sp,BorderLayout.CENTER);return p;}
    private JPanel buildExpiringPanel(){expiringModel=new DefaultTableModel(new Object[]{"Phòng","Người thuê","Hết hạn","Còn"},0){public boolean isCellEditable(int r,int c){return false;}};return sectionCard("Hợp đồng sắp hết hạn","Trong 30 ngày tới",expiringModel);}
    private JPanel buildUnpaidPanel(){unpaidModel=new DefaultTableModel(new Object[]{"Phòng","Tháng","Tổng tiền"},0){public boolean isCellEditable(int r,int c){return false;}};return sectionCard("Hóa đơn chưa thanh toán","Theo dõi công nợ",unpaidModel);}
    private JPanel buildAlertPanel(){alertModel=new DefaultTableModel(new Object[]{"Phòng","Hạn nộp","Trạng thái"},0){public boolean isCellEditable(int r,int c){return false;}};return sectionCard("Cảnh báo thu tiền","Quá hạn / 3 ngày tới",alertModel);}
    public void refresh(){if(cardsPanel==null)return;cardsPanel.removeAll();java.util.List<Room> rooms=dm.getRooms();int total=rooms.size(), empty=0,rented=0;for(Room r:rooms){if(Room.TRONG.equals(r.getStatus()))empty++;if(Room.DA_THUE.equals(r.getStatus()))rented++;}int tenants=dm.getTenants().size();int contracts=dm.getActiveContracts().size();int overdue=dm.getOverdueInvoices().size();int due=dm.getDueSoonInvoices(3).size();double revenue=dm.getRevenueForMonth(LocalDate.now().getMonthValue(),LocalDate.now().getYear());
        cardsPanel.add(card("room",String.valueOf(total),"Phòng trọ","Tổng số phòng",new Color(47,112,190)));cardsPanel.add(card("building",String.valueOf(empty),"Phòng trống","Sẵn sàng cho thuê",new Color(55,160,103)));cardsPanel.add(card("room",String.valueOf(rented),"Đã cho thuê","Đang có người ở",new Color(190,145,54)));cardsPanel.add(card("tenant",String.valueOf(tenants),"Người thuê","Khách đang quản lý",new Color(117,79,175)));cardsPanel.add(card("contract",String.valueOf(contracts),"Hợp đồng","Đang hiệu lực",new Color(57,157,151)));cardsPanel.add(card("money",money(revenue),"Doanh thu tháng","Doanh thu hiện tại",new Color(235,143,60)));cardsPanel.add(card("warning",String.valueOf(overdue),"Quá hạn","Hóa đơn cần thu ngay",new Color(218,94,96)));cardsPanel.add(card("calendar",String.valueOf(due),"Sắp đến hạn","Trong 3 ngày tới",new Color(221,159,64)));cardsPanel.revalidate();cardsPanel.repaint();fillTables();}
    private void fillTables(){expiringModel.setRowCount(0);for(Contract c:dm.getExpiringContracts(30)){Room r=dm.getRoomById(c.getRoomId());Tenant t=dm.getTenantById(c.getTenantId());expiringModel.addRow(new Object[]{r==null?"":r.getRoomNumber(),t==null?"":t.getFullName(),c.getEndDate()==null?"":c.getEndDate().getDayOfMonth(),c.daysUntilExpiry()});}
        unpaidModel.setRowCount(0);for(Invoice i:dm.getUnpaidInvoices()){Contract c=dm.getContractById(i.getContractId());Room r=c==null?null:dm.getRoomById(c.getRoomId());unpaidModel.addRow(new Object[]{r==null?"":r.getRoomNumber(),i.getMonth()+"/"+i.getYear(),money(i.getTotalAmount())});}
        alertModel.setRowCount(0);for(Invoice i:dm.getOverdueInvoices()){Contract c=dm.getContractById(i.getContractId());Room r=c==null?null:dm.getRoomById(c.getRoomId());String st="QUÁ HẠN "+i.daysOverdue()+" ngày";alertModel.addRow(new Object[]{r==null?"":r.getRoomNumber(),i.getDueDate()==null?"":i.getDueDate().format(DF),st});}for(Invoice i:dm.getDueSoonInvoices(3)){if(i.isOverdue())continue;Contract c=dm.getContractById(i.getContractId());Room r=c==null?null:dm.getRoomById(c.getRoomId());alertModel.addRow(new Object[]{r==null?"":r.getRoomNumber(),i.getDueDate()==null?"":i.getDueDate().format(DF),"SẮP ĐẾN HẠN"});}
    }
    private String money(double v){return String.format(Locale.US,"%,.0f ₫",v);}
    private static class RoundedPanel extends JPanel{private final Color bg;private final int radius;RoundedPanel(Color c,int r){bg=c;radius=r;setOpaque(false);}protected void paintComponent(Graphics g){Graphics2D x=(Graphics2D)g.create();x.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);x.setColor(bg);x.fillRoundRect(0,0,getWidth()-1,getHeight()-1,radius,radius);x.setColor(new Color(224,229,234));x.drawRoundRect(0,0,getWidth()-1,getHeight()-1,radius,radius);x.dispose();super.paintComponent(g);}}
    private static class ResponsiveGrid extends JPanel {
        private final int maxColumns;
        private final int hGap;
        private final int vGap;
        ResponsiveGrid(int maxColumns,int hGap,int vGap){this.maxColumns=maxColumns;this.hGap=hGap;this.vGap=vGap;setLayout(new GridLayout(0,maxColumns,hGap,vGap));}
        public void doLayout(){
            int width=getWidth();
            int columns=maxColumns;
            if(maxColumns==4) columns=width<760?1:width<1120?2:4;
            if(maxColumns==3) columns=width<700?1:width<1000?2:3;
            setLayout(new GridLayout(0,Math.max(1,columns),hGap,vGap));
            super.doLayout();
        }
    }
}
