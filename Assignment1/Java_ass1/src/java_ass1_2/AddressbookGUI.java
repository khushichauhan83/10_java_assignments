/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author root
 */

package java_ass1_2;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class AddressbookGUI extends JFrame {

    private ArrayList<Address> addressList = new ArrayList<>();

    JTextField nameField, homeAddrField, homePhoneField,
            businessAddrField, businessPhoneField,
            faxField, mobileField, pagerField;

    JTextArea displayArea;

    public AddressbookGUI() {

        setTitle("Address Book");
        setSize(600, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(8, 2));

        nameField = new JTextField();
        homeAddrField = new JTextField();
        homePhoneField = new JTextField();
        businessAddrField = new JTextField();
        businessPhoneField = new JTextField();
        faxField = new JTextField();
        mobileField = new JTextField();
        pagerField = new JTextField();

        inputPanel.add(new JLabel("Name"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Home Address"));
        inputPanel.add(homeAddrField);
        inputPanel.add(new JLabel("Home Phone"));
        inputPanel.add(homePhoneField);
        inputPanel.add(new JLabel("Business Address"));
        inputPanel.add(businessAddrField);
        inputPanel.add(new JLabel("Business Phone"));
        inputPanel.add(businessPhoneField);
        inputPanel.add(new JLabel("Fax"));
        inputPanel.add(faxField);
        inputPanel.add(new JLabel("Mobile"));
        inputPanel.add(mobileField);
        inputPanel.add(new JLabel("Pager"));
        inputPanel.add(pagerField);

        add(inputPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();

        JButton addBtn = new JButton("Add");
        JButton findBtn = new JButton("Display");
        JButton deleteBtn = new JButton("Delete");
        JButton clearBtn = new JButton("Clear");

        buttonPanel.add(addBtn);
        buttonPanel.add(findBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);

        add(buttonPanel, BorderLayout.CENTER);

        displayArea = new JTextArea(8, 40);
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.SOUTH);

        // ADD
        addBtn.addActionListener(e -> {
            Address addr = new Address(
                    nameField.getText(),
                    homeAddrField.getText(),
                    homePhoneField.getText(),
                    businessAddrField.getText(),
                    businessPhoneField.getText(),
                    faxField.getText(),
                    mobileField.getText(),
                    pagerField.getText()
            );
            addressList.add(addr);
            displayArea.setText("Record Added Successfully!");
        });

        // FIND
        findBtn.addActionListener(e -> {
            String name = nameField.getText();
            for (Address a : addressList) {
                if (a.getName().equalsIgnoreCase(name)) {
                    displayArea.setText(a.getDetails());
                    return;
                }
            }
            displayArea.setText("Record Not Found!");
        });

        // DELETE
        deleteBtn.addActionListener(e -> {
            String name = nameField.getText();
            for (Address a : addressList) {
                if (a.getName().equalsIgnoreCase(name)) {
                    addressList.remove(a);
                    displayArea.setText("Record Deleted!");
                    return;
                }
            }
            displayArea.setText("Record Not Found!");
        });

        // CLEAR
        clearBtn.addActionListener(e -> {
            nameField.setText("");
            homeAddrField.setText("");
            homePhoneField.setText("");
            businessAddrField.setText("");
            businessPhoneField.setText("");
            faxField.setText("");
            mobileField.setText("");
            pagerField.setText("");
            displayArea.setText("");
        });

        setVisible(true);
    }
    
    
    
    
    public static void main(String[] args) {
        new AddressbookGUI();
    }
}
