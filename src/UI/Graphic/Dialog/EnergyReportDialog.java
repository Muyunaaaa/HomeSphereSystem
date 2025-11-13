package UI.Graphic.Dialog;

import model.HomeSphereSystem;
import service.DeviceManagerService;
import service.EnergyReportingManagerService;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class EnergyReportDialog {

    public static void showEnergyReportDialog(Component parent, EnergyReportingManagerService service) {
        // 创建输入面板
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        JLabel startLabel = new JLabel("起始时间 (yyyy-MM-dd):");
        JTextField startField = new JTextField();
        JLabel endLabel = new JLabel("结束时间 (yyyy-MM-dd):");
        JTextField endField = new JTextField();

        panel.add(startLabel);
        panel.add(startField);
        panel.add(endLabel);
        panel.add(endField);

        int result = JOptionPane.showConfirmDialog(parent, panel, "生成能耗报告",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String startStr = startField.getText().trim();
            String endStr = endField.getText().trim();

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.setLenient(false); // 严格检查格式

            try {
                Date startDate = sdf.parse(startStr);
                Date endDate = sdf.parse(endStr);

                if (endDate.before(startDate)) {
                    JOptionPane.showMessageDialog(parent, "结束时间不能早于起始时间！",
                            "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 调用服务获取能耗结果，这里假设 service.calculateEnergyReport 返回字符串
                String report = service.lookupEnergyReporting(HomeSphereSystem.getInstance(), startDate, endDate);

                // 显示结果窗口
                JTextArea textArea = new JTextArea(report, 25, 50);
                textArea.setEditable(false);
                JScrollPane scrollPane = new JScrollPane(textArea);

                JOptionPane.showMessageDialog(parent, scrollPane, "能耗报告",
                        JOptionPane.INFORMATION_MESSAGE);

            } catch (ParseException e) {
                JOptionPane.showMessageDialog(parent, "日期格式不正确，请使用 yyyy-MM-dd！",
                        "错误", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(parent, "生成报告失败：" + e.getMessage(),
                        "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
