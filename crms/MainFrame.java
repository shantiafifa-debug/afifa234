package crms;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.UUID;

public class MainFrame extends JFrame {

    private AidManagement aidManagement;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JPanel homePanel, addBeneficiaryPanel, addAidPanel, showAidPanel, showBeneficiariesPanel;
    private JTable aidTable, beneficiaryTable;
    private TableRowSorter<DefaultTableModel> aidSorter, beneficiarySorter;
    private JLabel welcomeLabel;

    public MainFrame() {
        aidManagement = new AidManagement();
        setTitle("Charity Aid Organization");
        setSize(900,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(new Color(255, 240, 245));
        
        

        createHomePanel();
        createAddBeneficiaryPanel();
        createAddAidPanel();
        createShowAidPanel();
        createShowBeneficiariesPanel();

        
        mainPanel.add(homePanel, "Home");
        mainPanel.add(addBeneficiaryPanel, "AddBeneficiary");
        mainPanel.add(addAidPanel, "AddAid");
        mainPanel.add(showAidPanel, "ShowAid");
        mainPanel.add(showBeneficiariesPanel, "ShowBeneficiaries");

        add(mainPanel);
        cardLayout.show(mainPanel, "Home");

        startWelcomeAnimation();
    }

    private void createHomePanel() {
        homePanel = new JPanel(new BorderLayout());
        homePanel.setBackground(new Color(255, 228, 225));

        welcomeLabel = new JLabel(" Welcome to the Charitable Aid Association System ", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Tahoma", Font.BOLD, 26));
        welcomeLabel.setForeground(new Color(128, 0, 128));
        welcomeLabel.setBorder(new EmptyBorder(20,0,20,0));
        homePanel.add(welcomeLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(5,1,15,15));
        buttonPanel.setBorder(new EmptyBorder(50,200,50,200));
        buttonPanel.setBackground(new Color(255, 228, 225));

        JButton btnAddBeneficiary = createStyledButton("Register a New Beneficiary", Color.GREEN);
        btnAddBeneficiary.addActionListener(e -> cardLayout.show(mainPanel, "AddBeneficiary"));

        JButton btnAddAid = createStyledButton("Add New Aid", Color.BLUE);
        btnAddAid.addActionListener(e -> cardLayout.show(mainPanel, "AddAid"));

        JButton btnShowAid = createStyledButton("View Available Aid", new Color(255,140,0));
        btnShowAid.addActionListener(e -> {
            updateAidTable();
            cardLayout.show(mainPanel, "ShowAid");
        });

        JButton btnShowBeneficiaries = createStyledButton("View Registered Beneficiaries", new Color(199,21,133));
        btnShowBeneficiaries.addActionListener(e -> {
            updateBeneficiaryTable();
            cardLayout.show(mainPanel, "ShowBeneficiaries");
        });

        buttonPanel.add(btnAddBeneficiary);
        buttonPanel.add(btnAddAid);
        buttonPanel.add(btnShowAid);
        buttonPanel.add(btnShowBeneficiaries);

        homePanel.add(buttonPanel, BorderLayout.CENTER);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
        Color original = bgColor;
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) { btn.setBackground(original.brighter()); }
            public void mouseExited(java.awt.event.MouseEvent evt) { btn.setBackground(original); }
        });
        return btn;
    }

    private void startWelcomeAnimation() {
        new Thread(() -> {
            String text = welcomeLabel.getText();
            while(true){
                text = text.substring(1) + text.charAt(0);
                final String display = text;
                SwingUtilities.invokeLater(() -> welcomeLabel.setText(display));
                try { Thread.sleep(300); } catch (InterruptedException ignored) {}
            }
        }).start();
    }

    private void createAddBeneficiaryPanel() {
        addBeneficiaryPanel = new JPanel(new GridLayout(6,2,10,10));
        addBeneficiaryPanel.setBorder(new EmptyBorder(30,50,30,50));
        addBeneficiaryPanel.setBackground(new Color(255, 240, 245));

        JTextField nameField = new JTextField();
        JTextField locationField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField familySizeField = new JTextField();

        addBeneficiaryPanel.add(new JLabel("Name:"));
        addBeneficiaryPanel.add(nameField);
        addBeneficiaryPanel.add(new JLabel("location:"));
        addBeneficiaryPanel.add(locationField);
        addBeneficiaryPanel.add(new JLabel("Phone:"));
        addBeneficiaryPanel.add(phoneField);
        addBeneficiaryPanel.add(new JLabel("Family size:"));
        addBeneficiaryPanel.add(familySizeField);

        JButton submitButton = createStyledButton ("Registar", Color.GREEN);
        JButton backButton = createStyledButton("Back", Color.GRAY);

        submitButton.addActionListener((ActionEvent e) -> {
            try {
                String name = nameField.getText();
                String location = locationField.getText();
                String phone = phoneField.getText();
                int familySize = Integer.parseInt(familySizeField.getText());

                if (name.isEmpty() || location.isEmpty()) {
                    JOptionPane.showMessageDialog(this, " Name and Location are required fields ", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String id = UUID.randomUUID().toString().substring(0,8);
                Beneficiary b = new Beneficiary(id,name,location,phone,familySize);
                aidManagement.registerBeneficiary(b);
                JOptionPane.showMessageDialog(this,"Beneficiary registered successfully! ID: "+id);

                nameField.setText("");
                locationField.setText("");
                phoneField.setText("");
                familySizeField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,"Please enter a valid family size","Error",JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> cardLayout.show(mainPanel,"Home"));

        addBeneficiaryPanel.add(submitButton);
        addBeneficiaryPanel.add(backButton);
    }

    private void createAddAidPanel() {
        addAidPanel = new JPanel(new GridLayout(3,2,10,10));
        addAidPanel.setBorder(new EmptyBorder(30,50,30,50));
        addAidPanel.setBackground(new Color(255, 240, 245));

        JTextField aidNameField = new JTextField();
        JTextField aidQuantityField = new JTextField();
        JTextField priorityField = new JTextField();

        addAidPanel.add(new JLabel("Aid Name:"));
        addAidPanel.add(aidNameField);
        addAidPanel.add(new JLabel("Quantity:"));
        addAidPanel.add(aidQuantityField);
        addAidPanel.add(new JLabel("Aid Priority (Number):"));
        addAidPanel.add(priorityField);

        JButton submitAidButton = createStyledButton("Add", Color.BLUE);
        JButton backButton = createStyledButton("Back", Color.GRAY);

        submitAidButton.addActionListener(e -> {
            String name = aidNameField.getText();
            try {
                int quantity = Integer.parseInt(aidQuantityField.getText());
                int priority = Integer.parseInt(priorityField.getText());
                if (name.isEmpty() || quantity<=0){
                    JOptionPane.showMessageDialog(this,"Please enter a valid name and a quantity greater than zero","Error",JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String id = UUID.randomUUID().toString().substring(0,8);
                BasicAid aidItem = new BasicAid(id,name,quantity,priority);
                aidManagement.addAid(aidItem);
                JOptionPane.showMessageDialog(this,"The aid has been added successfully!");
                updateAidTable();

                aidNameField.setText("");
                aidQuantityField.setText("");
                priorityField.setText("");
            } catch(NumberFormatException ex){
                JOptionPane.showMessageDialog(this,"Please enter valid numbers for quantity and priority","Error",JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> cardLayout.show(mainPanel,"Home"));
        addAidPanel.add(submitAidButton);
        addAidPanel.add(backButton);
    }

    private void createShowAidPanel() {
        showAidPanel = new JPanel(new BorderLayout());
        showAidPanel.setBackground(new Color(255, 228, 225));

        aidTable = new JTable();
        aidTable.setRowHeight(25);
        aidTable.getTableHeader().setBackground(Color.PINK);
        aidTable.setGridColor(Color.LIGHT_GRAY);

        JTextField searchField = new JTextField();
        searchField.setFont(new Font("Arial", Font.PLAIN, 16));
        searchField.setBorder(BorderFactory.createTitledBorder("Search"));
        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String text = searchField.getText();
                aidSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
            }
        });

        aidSorter = new TableRowSorter<>((DefaultTableModel) aidTable.getModel());
        aidTable.setRowSorter(aidSorter);

        JButton backButton = createStyledButton("Back", Color.GRAY);
        backButton.addActionListener(e -> cardLayout.show(mainPanel,"Home"));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(searchField, BorderLayout.CENTER);
        topPanel.setBorder(new EmptyBorder(10,10,10,10));
        topPanel.setBackground(new Color(255,228,225));

        showAidPanel.add(topPanel, BorderLayout.NORTH);
        showAidPanel.add(new JScrollPane(aidTable),BorderLayout.CENTER);
        showAidPanel.add(backButton,BorderLayout.SOUTH);
    }

    private void updateAidTable(){
        String[] columnNames = {"ID","Aid Name","Available Quantity","Priority"};
        List<AidItem> aids = aidManagement.getAllAids();
        Object[][] data = new Object[aids.size()][4];
        for (int i=0;i<aids.size();i++){
            AidItem a = aids.get(i);
            data[i][0]=a.getId();
            data[i][1]=a.getName();
            data[i][2]=a.getQuantity();
            data[i][3]=a.priorityLevel;
        }
        DefaultTableModel model = new DefaultTableModel(data,columnNames);
        aidTable.setModel(model);
        aidSorter.setModel(model);
    }

    private void createShowBeneficiariesPanel() {
        showBeneficiariesPanel = new JPanel(new BorderLayout());
        showBeneficiariesPanel.setBackground(new Color(255, 228, 225));

        beneficiaryTable = new JTable();
        beneficiaryTable.setRowHeight(25);
        beneficiaryTable.getTableHeader().setBackground(Color.PINK);
        beneficiaryTable.setGridColor(Color.LIGHT_GRAY);

        JTextField searchField = new JTextField();
        searchField.setFont(new Font("Arial", Font.PLAIN, 16));
        searchField.setBorder(BorderFactory.createTitledBorder("Search"));
        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String text = searchField.getText();
                beneficiarySorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
            }
        });

        beneficiarySorter = new TableRowSorter<>((DefaultTableModel) beneficiaryTable.getModel());
        beneficiaryTable.setRowSorter(beneficiarySorter);

        JButton backButton = createStyledButton("Back", Color.GRAY);
        backButton.addActionListener(e -> cardLayout.show(mainPanel,"Home"));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(searchField, BorderLayout.CENTER);
        topPanel.setBorder(new EmptyBorder(10,10,10,10));
        topPanel.setBackground(new Color(255,228,225));

        showBeneficiariesPanel.add(topPanel, BorderLayout.NORTH);
        showBeneficiariesPanel.add(new JScrollPane(beneficiaryTable),BorderLayout.CENTER);
        showBeneficiariesPanel.add(backButton,BorderLayout.SOUTH);
    }

    private void updateBeneficiaryTable(){
        String[] columnNames = {"ID","Name","Location","Phone","Family size"};
        List<Beneficiary> beneficiaries = aidManagement.getAllBeneficiaries();
        Object[][] data = new Object[beneficiaries.size()][5];
        for(int i=0;i<beneficiaries.size();i++){
            Beneficiary b = beneficiaries.get(i);
            data[i][0]=b.getId();
            data[i][1]=b.getName();
            data[i][2]=b.getLocation();
            data[i][3]=b.getPhone();
            data[i][4]=b.getFamilySize();
        }
        DefaultTableModel model = new DefaultTableModel(data,columnNames);
        beneficiaryTable.setModel(model);
        beneficiarySorter.setModel(model);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}












