import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Payment Interface
interface Payment {

    void makePayment(double amount);

    String generateBill();
}

// CreditCard Class
class CreditCard implements Payment {

    private String cardHolderName;
    private String cardNumber;
    private double balance;
    private double lastPayment;

    // Constructor
    public CreditCard(String cardHolderName,
                      String cardNumber,
                      double balance) {

        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this.balance = balance;
        this.lastPayment = 0;
    }

    // Card Validation
    private boolean validateCard() {

        return cardNumber.matches("\\d{16}");
    }

    // Make Payment
    @Override
    public void makePayment(double amount) {

        if (!validateCard()) {

            throw new IllegalArgumentException(
                    "Invalid Credit Card Number! Enter 16 digits.");
        }

        if (amount <= 0) {

            throw new IllegalArgumentException(
                    "Payment amount must be greater than 0.");
        }

        if (amount > balance) {

            throw new IllegalArgumentException(
                    "Insufficient balance!");
        }

        balance -= amount;
        lastPayment = amount;
    }

    // Generate Bill
    @Override
    public String generateBill() {

        String hiddenNumber = "Invalid Card";

        // Safe substring
        if (cardNumber != null && cardNumber.length() >= 4) {

            hiddenNumber =
                    "**** **** **** "
                            + cardNumber.substring(
                            cardNumber.length() - 4);
        }

        return "\n========== CREDIT CARD BILL ==========\n"
                + "\nCard Holder : " + cardHolderName
                + "\nCard Number : " + hiddenNumber
                + "\nLast Payment : Rs. " + lastPayment
                + "\nRemaining Balance : Rs. " + balance
                + "\n\n======================================";
    }
}

// Main GUI Class
public class CreditCardPaymentSystem
        extends JFrame
        implements ActionListener {

    JLabel lblTitle, lblName,
            lblCard, lblBalance, lblAmount;

    JTextField txtName,
            txtCard,
            txtBalance,
            txtAmount;

    JButton btnPay, btnBill;

    JTextArea area;

    CreditCard card;

    // Constructor
    CreditCardPaymentSystem() {

        // Window Settings
        setTitle("Credit Card Payment System");
        setSize(650, 600);
        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        // Background Color
        getContentPane().setBackground(
                new Color(240, 248, 255));

        // Title
        lblTitle = new JLabel(
                "CREDIT CARD PAYMENT SYSTEM");

        lblTitle.setFont(
                new Font("Arial",
                        Font.BOLD,
                        24));

        lblTitle.setForeground(
                new Color(0, 51, 102));

        lblTitle.setBounds(
                120,
                20,
                400,
                40);

        add(lblTitle);

        // Fonts
        Font labelFont =
                new Font("Arial",
                        Font.BOLD,
                        16);

        Font textFont =
                new Font("Arial",
                        Font.PLAIN,
                        15);

        // Labels
        lblName = new JLabel(
                "Card Holder Name");

        lblName.setFont(labelFont);

        lblName.setBounds(
                50,
                100,
                180,
                30);

        add(lblName);

        lblCard = new JLabel(
                "Card Number");

        lblCard.setFont(labelFont);

        lblCard.setBounds(
                50,
                150,
                180,
                30);

        add(lblCard);

        lblBalance = new JLabel(
                "Initial Balance");

        lblBalance.setFont(labelFont);

        lblBalance.setBounds(
                50,
                200,
                180,
                30);

        add(lblBalance);

        lblAmount = new JLabel(
                "Payment Amount");

        lblAmount.setFont(labelFont);

        lblAmount.setBounds(
                50,
                250,
                180,
                30);

        add(lblAmount);

        // Text Fields
        txtName = new JTextField();

        txtName.setFont(textFont);

        txtName.setBounds(
                250,
                100,
                300,
                35);

        add(txtName);

        txtCard = new JTextField();

        txtCard.setFont(textFont);

        txtCard.setBounds(
                250,
                150,
                300,
                35);

        add(txtCard);

        txtBalance = new JTextField();

        txtBalance.setFont(textFont);

        txtBalance.setBounds(
                250,
                200,
                300,
                35);

        add(txtBalance);

        txtAmount = new JTextField();

        txtAmount.setFont(textFont);

        txtAmount.setBounds(
                250,
                250,
                300,
                35);

        add(txtAmount);

        // Buttons
        btnPay = new JButton(
                "Make Payment");

        btnPay.setBounds(
                120,
                320,
                170,
                45);

        btnPay.setBackground(
                new Color(0, 102, 204));

        btnPay.setForeground(
                Color.WHITE);

        btnPay.setFont(
                new Font("Arial",
                        Font.BOLD,
                        15));

        add(btnPay);

        btnBill = new JButton(
                "Generate Bill");

        btnBill.setBounds(
                330,
                320,
                170,
                45);

        btnBill.setBackground(
                new Color(0, 153, 76));

        btnBill.setForeground(
                Color.WHITE);

        btnBill.setFont(
                new Font("Arial",
                        Font.BOLD,
                        15));

        add(btnBill);

        // Text Area
        area = new JTextArea();

        area.setEditable(false);

        area.setFont(
                new Font("Monospaced",
                        Font.PLAIN,
                        16));

        area.setBackground(
                Color.WHITE);

        JScrollPane pane =
                new JScrollPane(area);

        pane.setBounds(
                50,
                400,
                540,
                120);

        add(pane);

        // Button Actions
        btnPay.addActionListener(this);
        btnBill.addActionListener(this);

        setVisible(true);
    }

    // Action Events
    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            String name =
                    txtName.getText();

            String number =
                    txtCard.getText();

            double balance =
                    Double.parseDouble(
                            txtBalance.getText());

            double amount =
                    Double.parseDouble(
                            txtAmount.getText());

            // Create card object once
            if (card == null) {

                card = new CreditCard(
                        name,
                        number,
                        balance);
            }

            // Make Payment
            if (e.getSource() == btnPay) {

                card.makePayment(amount);

                area.setText(
                        "Payment Successful!\n\n"
                                + "Paid Amount : ₹"
                                + amount);
            }

            // Generate Bill
            if (e.getSource() == btnBill) {

                area.setText(
                        card.generateBill());
            }

        } catch (Exception ex) {

            area.setText(
                    "Error : "
                            + ex.getMessage());
        }
    }

    // Main Method
    public static void main(String[] args) {

        new CreditCardPaymentSystem();
    }
}