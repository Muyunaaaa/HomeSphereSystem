package UI.Graphic.Panel;

import UI.Graphic.Dialog.EnergyReportDialog;
import UI.Graphic.Dialog.LookUpRunningLogsDialog;
import service.EnergyReportingManagerService;
import util.UI.UIUtils;

import javax.swing.*;
import java.awt.*;

public class EnergyReportingPanel extends JPanel {
    private JButton lookUpRunninglogsButton, EnergyReportButton;
    private EnergyReportingManagerService energyReportingManagerService;

    public EnergyReportingPanel() {
        energyReportingManagerService = new EnergyReportingManagerService();

        setLayout(new BorderLayout(10, 10));

        JPanel panel = new JPanel();
        lookUpRunninglogsButton = UIUtils.createBoardlessButton("查看运行日志", Color.GRAY);
        UIUtils.addHoverEffect(lookUpRunninglogsButton, Color.GRAY, Color.LIGHT_GRAY);

        EnergyReportButton = UIUtils.createBoardlessButton("生成能耗报告", Color.GRAY);
        UIUtils.addHoverEffect(EnergyReportButton,  Color.GRAY, Color.LIGHT_GRAY);
        panel.add(lookUpRunninglogsButton);
        panel.add(EnergyReportButton);
        add(panel, BorderLayout.CENTER);

        lookUpRunninglogsButton.addActionListener(e -> LookUpRunningLogsDialog.showLookUpRunningLogsDialog(this));
        EnergyReportButton.addActionListener(e -> EnergyReportDialog.showEnergyReportDialog(this,energyReportingManagerService));
    }
}
