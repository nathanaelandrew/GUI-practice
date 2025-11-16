package FoodOrderingSystem;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FoodOrderingSystem extends JFrame {
    private JPanel contentPanel;
    private JCheckBox cPizza;
    private JCheckBox cBurger;
    private JCheckBox cFries;
    private JCheckBox cSoftDrinks;
    private JCheckBox cTea;
    private JCheckBox cSundae;
    private JRadioButton rbNone;
    private JRadioButton rb5;
    private JRadioButton rb10;
    private JRadioButton rb15;
    private JLabel foods;
    private JLabel discount;
    private JButton btnOrder;
    private JLabel pPizza;
    private JLabel pBurger;
    private JLabel pFries;
    private JLabel pSoftDrinks;
    private JLabel pTea;
    private JLabel pSundae;




    public FoodOrderingSystem() {
        setTitle("Food Ordering System");
        setContentPane(contentPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();

        btnOrder.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(FoodOrderingSystem.this, String.format("The total price is Php %.2f", getTotal()), "Total Price", JOptionPane.WARNING_MESSAGE);
                return;
            }
        });
    }

    private double getTotal() {
        double total = 0;
        double temp = 0;

        if (cPizza.isSelected()) {
            total += 100;
        }

        if (cBurger.isSelected()) {
            total += 80;
        }

        if (cFries.isSelected()) {
            total += 65;
        }

        if (cSoftDrinks.isSelected()) {
            total += 55;
        }

        if (cTea.isSelected()) {
            total += 50;
        }

        if (cSundae.isSelected()) {
            total += 40;
        }

        if(rbNone.isSelected()) {
            return total;
        } else if(rb5.isSelected()) {
            temp = total * 0.05;
            total -= temp;
        } else if(rb10.isSelected()) {
            temp = total * 0.10;
            total -= temp;
        } else if(rb15.isSelected()) {
            temp = total * 0.15;
            total -= temp;
        }

        return total;
    }
}
