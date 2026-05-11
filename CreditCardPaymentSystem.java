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

    private String cardHolder;
    private String cardNumber;
    private double balance;
    private double lastPayment;

    public CreditCard(String cardHolder,
                      String cardNumber,
                      double balance) {

        this.cardHolder = cardHolder;
        this.cardNumber = cardNumber;
        this.balance = balance;
    }

    @Override
    public void makePayment(double amount) {

        if (amount <= 0) {

            JOptionPane.showMessageDialog(null,
                    "Invalid Amount!");
            return;
        }

        if (amount > balance) {

            JOptionPane.showMessageDialog(null,
                    "Insufficient Balance!");
            return;
        }

        balance = balance - amount;
        lastPayment = amount;

        JOptionPane.showMessageDialog(null,
                "Payment Successful!");
    }

    @Override
    public String generateBill() {

        return "===== CREDIT CARD BILL =====\n"
                + "Card Holder : " + cardHolder + "\n"
                + "Card Number : " + cardNumber + "\n"
                + "Last Payment : ₹" + lastPayment + "\n"
                + "Remaining Balance : ₹" + balance;
    }
}

// GUI Class
public class CreditCardPaymentSystem extends JFrame
        implements ActionListener {

    JLabel l1, l2, l3, l4;
    JTextField t1, t2, t3, t4;
    JButton payButton, billButton;
    JTextArea area;

    CreditCard card;

    CreditCardPaymentSystem() {

        setTitle("Credit Card Payment System");

        setSize(500, 500);

        setLayout(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Labels
        l1 = new JLabel("Card Holder Name");
        l1.setBounds(50, 30, 150, 30);
        add(l1);

        l2 = new JLabel("Card Number");
        l2.setBounds(50, 80, 150, 30);
        add(l2);

        l3 = new JLabel("Initial Balance");
        l3.setBounds(50, 130, 150, 30);
        add(l3);

        l4 = new JLabel("Payment Amount");
        l4.setBounds(50, 180, 150, 30);
        add(l4);

        // Text Fields
        t1 = new JTextField();
        t1.setBounds(220, 30, 180, 30);
        add(t1);

        t2 = new JTextField();
        t2.setBounds(220, 80, 180, 30);
        add(t2);

        t3 = new JTextField();
        t3.setBounds(220, 130, 180, 30);
        add(t3);

        t4 = new JTextField();
        t4.setBounds(220, 180, 180, 30);
        add(t4);

        // Buttons
        payButton = new JButton("Make Payment");
        payButton.setBounds(50, 250, 150, 40);
        add(payButton);

        billButton = new JButton("Generate Bill");
        billButton.setBounds(230, 250, 150, 40);
        add(billButton);

        // Text Area
        area = new JTextArea();
        area.setBounds(50, 320, 350, 100);
        add(area);

        // Button Actions
        payButton.addActionListener(this);
        billButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            String name = t1.getText();
            String number = t2.getText();

            double balance =
                    Double.parseDouble(t3.getText());

            double payment =
                    Double.parseDouble(t4.getText());

            card = new CreditCard(name,
                    number,
                    balance);

            if (e.getSource() == payButton) {

                card.makePayment(payment);
            }

            if (e.getSource() == billButton) {

                area.setText(card.generateBill());
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(null,
                    "Please Enter Valid Data!");
        }
    }

    public static void main(String[] args) {

        new CreditCardPaymentSystem();
    }
}