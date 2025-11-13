package UI.Graphic.Panel;

import UI.Graphic.Dialog.AddMemberDialog;
import UI.Graphic.Dialog.RemoveMemberDialog;
import model.HomeSphereSystem;
import model.User;
import service.MemberManageService;
import util.UI.UIUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MemberPanel extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton, deleteButton;
    private MemberManageService memberManageService;

    public MemberPanel() {
        memberManageService = new MemberManageService();

        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("成员管理");
        titleLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);

        // 创建表格，设置其为滑动面板
        String[] columns = {"成员ID", "用户名"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // 初始化表格数据
        refreshTable();

        // 按钮面板
        JPanel buttonPanel = new JPanel();
        addButton = UIUtils.createBoardlessButton("添加成员",Color.GRAY);
        UIUtils.addHoverEffect(addButton,  Color.GRAY, Color.LIGHT_GRAY);
        deleteButton = UIUtils.createBoardlessButton("删除成员",Color.GRAY);
        UIUtils.addHoverEffect(deleteButton,  Color.GRAY, Color.LIGHT_GRAY);
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // 添加按钮监听器
        addButton.addActionListener(e -> AddMemberDialog.showAddMemberDialog(this, memberManageService));
        deleteButton.addActionListener(e -> RemoveMemberDialog.showRemoveMemberDialog(this, memberManageService));

        // 双击查看详情
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = table.getSelectedRow();
                    if (row != -1) {
                        User u = HomeSphereSystem.getInstance().getHousehold().getUsers().get(row);
                        showUserDetail(u);
                    }
                }
            }
        });
    }

    public void refreshTable() {
        tableModel.setRowCount(0); // 清空
        for (User u : HomeSphereSystem.getInstance().getHousehold().getUsers()) {
            tableModel.addRow(new Object[]{u.getUserId(), u.getUserName()});
        }
    }

    private void showUserDetail(User u) {
        JOptionPane.showMessageDialog(this,
                "ID: " + u.getUserId() + "\n用户名: " + u.getUserName() +
                        "\n邮箱: " + u.getemail() + "\n管理员: " + ((u.isAdmin())?"是":"否"),
                "成员详情",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
