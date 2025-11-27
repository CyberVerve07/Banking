import javax.swing.*;
import java.awt.*;

 class BankUI extends JFrame {

    private CardLayout cardLayout;
    private JPanel centerCards;

    public BankUI() {
        setTitle("SKY Bank Limited - Service");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Top header (logo + bank name)
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(0, 102, 153));
        JLabel bankName = new JLabel("SKY BANK LIMITED", JLabel.LEFT);
        bankName.setForeground(Color.WHITE);
        bankName.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.add(bankName, BorderLayout.WEST);

        // Left menu
        JPanel leftMenu = new JPanel();
        leftMenu.setBackground(new Color(230, 242, 255));
        leftMenu.setLayout(new GridLayout(8, 1, 5, 5));

        JButton btnHome = new JButton("Home");
        JButton btnCustomer = new JButton("Customer Details");
        JButton btnDeposit = new JButton("Deposit");
        JButton btnWithdraw = new JButton("Withdraw");
        JButton btnTransfer = new JButton("Fund Transfer");
        JButton btnReports = new JButton("Reports");
        JButton btnATM = new JButton("ATM Screen");
        JButton btnExit = new JButton("Exit");

        leftMenu.add(btnHome);
        leftMenu.add(btnCustomer);
        leftMenu.add(btnDeposit);
        leftMenu.add(btnWithdraw);
        leftMenu.add(btnTransfer);
        leftMenu.add(btnReports);
        leftMenu.add(btnATM);
        leftMenu.add(btnExit);

        // Center panels using CardLayout
        cardLayout = new CardLayout();
        centerCards = new JPanel(cardLayout);

        centerCards.add(createHomePanel(), "HOME");
        centerCards.add(createCustomerPanel(), "CUSTOMER");
        centerCards.add(createDepositPanel(), "DEPOSIT");
        centerCards.add(createWithdrawPanel(), "WITHDRAW");
        centerCards.add(createTransferPanel(), "TRANSFER");
        centerCards.add(createReportsPanel(), "REPORTS");
        centerCards.add(createATMScreen(), "ATM");

        // Status bar
        JLabel status = new JLabel(" Welcome to SKY Bank Service  |");
        status.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));

        // Layout main frame
        setLayout(new BorderLayout(5, 5));
        add(header, BorderLayout.NORTH);
        add(leftMenu, BorderLayout.WEST);
        add(centerCards, BorderLayout.CENTER);
        add(status, BorderLayout.SOUTH);

        // Button actions (sirf cards switch)
        btnHome.addActionListener(e -> cardLayout.show(centerCards, "HOME"));
        btnCustomer.addActionListener(e -> cardLayout.show(centerCards, "CUSTOMER"));
        btnDeposit.addActionListener(e -> cardLayout.show(centerCards, "DEPOSIT"));
        btnWithdraw.addActionListener(e -> cardLayout.show(centerCards, "WITHDRAW"));
        btnTransfer.addActionListener(e -> cardLayout.show(centerCards, "TRANSFER"));
        btnReports.addActionListener(e -> cardLayout.show(centerCards, "REPORTS"));
        btnATM.addActionListener(e -> cardLayout.show(centerCards, "ATM"));
        btnExit.addActionListener(e -> System.exit(0));
    }

    // ====== Different UI screens (sirf design) ======

    private JPanel createHomePanel() {
        JPanel p = new JPanel(new BorderLayout());
        JLabel msg = new JLabel("Welcome to SKY Bank Main Dashboard", JLabel.CENTER);
        msg.setFont(new Font("Segoe UI", Font.BOLD, 20));
        p.add(msg, BorderLayout.CENTER);
        return p;
    }

    private JPanel createCustomerPanel() {
        JPanel p = new JPanel();
        p.setLayout(new GridLayout(6, 2, 8, 8));
        p.setBorder(BorderFactory.createTitledBorder("Open New Account"));

        p.add(new JLabel("Account No:"));
        p.add(new JTextField());
        p.add(new JLabel("Customer Name:"));
        p.add(new JTextField());
        p.add(new JLabel("Father's Name:"));
        p.add(new JTextField());
        p.add(new JLabel("Address:"));
        p.add(new JTextField());
        p.add(new JLabel("Mobile No:"));
        p.add(new JTextField());
        p.add(new JLabel("Account Type:"));
        p.add(new JComboBox<>(new String[]{"Savings", "Current"}));

        return p;
    }

    private JPanel createDepositPanel() {
        JPanel p = new JPanel(new GridLayout(4, 2, 8, 8));
        p.setBorder(BorderFactory.createTitledBorder("Cash Deposit"));
        p.add(new JLabel("Account No:"));
        p.add(new JTextField());
        p.add(new JLabel("Customer Name:"));
        p.add(new JTextField());
        p.add(new JLabel("Amount:"));
        p.add(new JTextField());
        p.add(new JLabel("Date:"));
        p.add(new JTextField("dd-mm-yyyy"));
        return p;
    }

    private JPanel createWithdrawPanel() {
        JPanel p = new JPanel(new GridLayout(4, 2, 8, 8));
        p.setBorder(BorderFactory.createTitledBorder("Cash Withdrawal"));
        p.add(new JLabel("Account No:"));
        p.add(new JTextField());
        p.add(new JLabel("Customer Name:"));
        p.add(new JTextField());
        p.add(new JLabel("Amount:"));
        p.add(new JTextField());
        p.add(new JLabel("Date:"));
        p.add(new JTextField("dd-mm-yyyy"));
        return p;
    }

    private JPanel createTransferPanel() {
        JPanel p = new JPanel(new GridLayout(5, 2, 8, 8));
        p.setBorder(BorderFactory.createTitledBorder("Fund Transfer"));
        p.add(new JLabel("From Account:"));
        p.add(new JTextField());
        p.add(new JLabel("To Account:"));
        p.add(new JTextField());
        p.add(new JLabel("Amount:"));
        p.add(new JTextField());
        p.add(new JLabel("Narration:"));
        p.add(new JTextField());
        p.add(new JLabel("Date:"));
        p.add(new JTextField("dd-mm-yyyy"));
        return p;
    }

    private JPanel createReportsPanel() {
        JPanel p = new JPanel(new BorderLayout());
        String[] cols = {"Account No", "Customer Name", "Balance"};
        String[][] data = {
                {"1001", "Demo User 1", "5000"},
                {"1002", "Demo User 2", "12000"}
        };
        JTable table = new JTable(data, cols);
        p.setBorder(BorderFactory.createTitledBorder("Customer List (Demo Data)"));
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        return p;
    }

    private JPanel createATMScreen() {
        JPanel atm = new JPanel(new BorderLayout());
        atm.setBorder(BorderFactory.createTitledBorder("ATM Service"));

        // Left keypad side (buttons)
        JPanel left = new JPanel(new GridLayout(5, 1, 5, 5));
        left.add(new JButton("Balance Enquiry"));
        left.add(new JButton("Cash Withdraw"));
        left.add(new JButton("Mini Statement"));
        left.add(new JButton("PIN Change"));
        left.add(new JButton("Exit"));

        // Center ATM display (just design)
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        JLabel lblScreen = new JLabel("Welcome to SKY Bank ATM", JLabel.CENTER);
        lblScreen.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblScreen.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextArea info = new JTextArea(
                "Insert your card and follow the on-screen instructions.\n\n(This is demo front-end only)");
        info.setEditable(false);
        info.setBackground(new Color(245, 245, 245));
        info.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        center.add(lblScreen);
        center.add(Box.createVerticalStrut(20));
        center.add(info);

        atm.add(left, BorderLayout.WEST);
        atm.add(center, BorderLayout.CENTER);
        return atm;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankUI().setVisible(true));
    }
}
