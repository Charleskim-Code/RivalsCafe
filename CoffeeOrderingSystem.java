import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CoffeeOrderingSystem extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JFrame frame;

	// ===== LABELS =====
	private JLabel chooseOrder, lblCoffee, lblNonCoffee, lblPastries, lblDesserts, lblDiscount;

	// ===== COFFEE =====
	private JCheckBox chkbxEspresso, chkbxAmericano, chkbxCappuccino, chkbxCaramel, chkbxMocha;
	private JTextField qtyEspresso, qtyAmericano, qtyCappuccino, qtyCaramel, qtyMocha;

	// ESPRESSO ADD-ONS
	private JCheckBox chkbxEspressoAddOn1, chkbxEspressoAddOn2, chkbxEspressoAddOn3, chkbxEspressoAddOn4,
			chkbxEspressoAddOn5;

	// AMERICANO ADD-ONS
	private JCheckBox chkbxAmericanoAddOn1, chkbxAmericanoAddOn2, chkbxAmericanoAddOn3, chkbxAmericanoAddOn4,
			chkbxAmericanoAddOn5;

	// CAPPACCINO ADD-ONS
	private JCheckBox chkbxCappuccinoAddOn1, chkbxCappuccinoAddOn2, chkbxCappuccinoAddOn3, chkbxCappuccinoAddOn4,
			chkbxCappuccinoAddOn5;

	// CARAMEL ADD-ONS
	private JCheckBox chkbxCaramelAddOn1, chkbxCaramelAddOn2, chkbxCaramelAddOn3, chkbxCaramelAddOn4,
			chkbxCaramelAddOn5;

	// MOCHA ADD-ONS
	private JCheckBox chkbxMochaAddOn1, chkbxMochaAddOn2, chkbxMochaAddOn3, chkbxMochaAddOn4, chkbxMochaAddOn5;

	// ===== NON COFFEE =====
	private JCheckBox chkbxHotChocolate, chkbxMatchaLatte, chkbxStrawberryMilk, chkbxFreshLemonade;
	private JTextField qtyHotChocolate, qtyMatchaLatte, qtyStrawberryMilk, qtyFreshLemonade;

	// HOT CHOCOLATE ADD-ONS
	private JCheckBox chkbxHotChocolateAddOn1, chkbxHotChocolateAddOn2, chkbxHotChocolateAddOn3,
			chkbxHotChocolateAddOn4, chkbxHotChocolateAddOn5;

	// MATCHA ADD-ONS
	private JCheckBox chkbxMatchaLatteAddOn1, chkbxMatchaLatteAddOn2, chkbxMatchaLatteAddOn3, chkbxMatchaLatteAddOn4,
			chkbxMatchaLatteAddOn5;

	// STRAWBERRY MILK ADD-ONS
	private JCheckBox chkbxStrawberryMilkAddOn1, chkbxStrawberryMilkAddOn2, chkbxStrawberryMilkAddOn3,
			chkbxStrawberryMilkAddOn4, chkbxStrawberryMilkAddOn5;

	// FRESH LEMONADE ADD-ONS
	private JCheckBox chkbxFreshLemonadeAddOn1, chkbxFreshLemonadeAddOn2, chkbxFreshLemonadeAddOn3,
			chkbxFreshLemonadeAddOn4, chkbxFreshLemonadeAddOn5;

	// ===== PASTRIES =====
	private JCheckBox chkbxCroissant, chkbxChocolateCroissant, chkbxBlueberryMuffin, chkbxBananaBread,
			chkbxCinnamonRoll;
	private JTextField qtyCroissant, qtyChocolateCroissant, qtyBlueberryMuffin, qtyBananaBread, qtyCinnamonRoll;

	// ===== DESSERTS =====
	private JCheckBox chkbxCheesecake, chkbxChocolateCake, chkbxBrownies, chkbxDonut, chkbxIceCream;
	private JTextField qtyCheesecake, qtyChocolateCake, qtyBrownies, qtyDonut, qtyIceCream;

	// ARRAYS FOR GROPINGS
	private JCheckBox[] allCategoriesCheckboxes;
	private JCheckBox[] allAddOns;
	private JTextField[] allQtyFields;

	// ===== DISCOUNTS =====
	private JRadioButton rdbtnStudentDiscount, rdbtnSeniorDiscount;
	private ButtonGroup discountGroup;
	private double discount = 0;
	private double total = 0;
	private String inputAge;
	private int userAge = 0;

	// ===== BUTTONS =====
	private JButton btnPlaceOrder, btnClear;

	// ===== RECEIPT =====
	private JTextArea textArea;
	private JScrollPane scrollPane;

	public CoffeeOrderingSystem() {
		frame = new JFrame("CAFE ORDERING SYSTEM");
		frame.setSize(1380, 700);
		frame.setLayout(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setBackground(new Color(222, 184, 135));
		frame.setLocationRelativeTo(null);

		ImageIcon image = new ImageIcon("CafeRivals.png");
		frame.setIconImage(image.getImage());

		// ===== LOGO INSIDE THE FRAME =====
		ImageIcon bigLogo = new ImageIcon("CafeRivals.png");
		Image scaledImg = bigLogo.getImage().getScaledInstance(330, 330, Image.SCALE_SMOOTH);
		JLabel lblBigImage = new JLabel(new ImageIcon(scaledImg));
		lblBigImage.setBounds(600, 375, 330, 330);
		frame.add(lblBigImage);

		chooseOrder = new JLabel("====== CHOOSE YOUR DRINKS & SNACKS ======");
		chooseOrder.setFont(new Font("Tahoma", Font.BOLD, 18));
		chooseOrder.setBounds(250, 20, 600, 25);
		frame.add(chooseOrder);

		// ===== COFFEE =====
		lblCoffee = new JLabel("COFFEE MENU:");
		lblCoffee.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblCoffee.setBounds(25, 50, 150, 25);
		frame.add(lblCoffee);

		// ESPRESSO
		chkbxEspresso = new JCheckBox("Espresso - ₱90");
		chkbxEspresso.setBounds(25, 70, 150, 25);
		chkbxEspresso.setBackground(new Color(222, 184, 135));
		frame.add(chkbxEspresso);

		qtyEspresso = new JTextField("1");
		qtyEspresso.setBounds(180, 70, 40, 25);
		frame.add(qtyEspresso);

		chkbxEspressoAddOn1 = new JCheckBox("Extra Shot - ₱30");
		chkbxEspressoAddOn1.setBounds(240, 70, 130, 25);
		chkbxEspressoAddOn1.setBackground(new Color(222, 184, 135));
		frame.add(chkbxEspressoAddOn1);

		chkbxEspressoAddOn2 = new JCheckBox("Extra Syrup - ₱30");
		chkbxEspressoAddOn2.setBounds(375, 70, 135, 25);
		chkbxEspressoAddOn2.setBackground(new Color(222, 184, 135));
		frame.add(chkbxEspressoAddOn2);

		chkbxEspressoAddOn3 = new JCheckBox("Whipped Cream - ₱35");
		chkbxEspressoAddOn3.setBounds(515, 70, 160, 25);
		chkbxEspressoAddOn3.setBackground(new Color(222, 184, 135));
		frame.add(chkbxEspressoAddOn3);

		chkbxEspressoAddOn4 = new JCheckBox("Extra Ice - ₱15");
		chkbxEspressoAddOn4.setBounds(680, 70, 120, 25);
		chkbxEspressoAddOn4.setBackground(new Color(222, 184, 135));
		frame.add(chkbxEspressoAddOn4);

		chkbxEspressoAddOn5 = new JCheckBox("Upgrade Large - ₱30");
		chkbxEspressoAddOn5.setBounds(805, 70, 160, 25);
		chkbxEspressoAddOn5.setBackground(new Color(222, 184, 135));
		frame.add(chkbxEspressoAddOn5);

		// AMERICANO
		chkbxAmericano = new JCheckBox("Americano - ₱110");
		chkbxAmericano.setBounds(25, 100, 150, 25);
		chkbxAmericano.setBackground(new Color(222, 184, 135));
		frame.add(chkbxAmericano);

		qtyAmericano = new JTextField("1");
		qtyAmericano.setBounds(180, 100, 40, 25);
		frame.add(qtyAmericano);

		chkbxAmericanoAddOn1 = new JCheckBox("Extra Shot - ₱30");
		chkbxAmericanoAddOn1.setBounds(240, 100, 130, 25);
		chkbxAmericanoAddOn1.setBackground(new Color(222, 184, 135));
		frame.add(chkbxAmericanoAddOn1);

		chkbxAmericanoAddOn2 = new JCheckBox("Extra Syrup - ₱30");
		chkbxAmericanoAddOn2.setBounds(375, 100, 135, 25);
		chkbxAmericanoAddOn2.setBackground(new Color(222, 184, 135));
		frame.add(chkbxAmericanoAddOn2);

		chkbxAmericanoAddOn3 = new JCheckBox("Whipped Cream - ₱35");
		chkbxAmericanoAddOn3.setBounds(515, 100, 160, 25);
		chkbxAmericanoAddOn3.setBackground(new Color(222, 184, 135));
		frame.add(chkbxAmericanoAddOn3);

		chkbxAmericanoAddOn4 = new JCheckBox("Extra Ice - ₱15");
		chkbxAmericanoAddOn4.setBounds(680, 100, 120, 25);
		chkbxAmericanoAddOn4.setBackground(new Color(222, 184, 135));
		frame.add(chkbxAmericanoAddOn4);

		chkbxAmericanoAddOn5 = new JCheckBox("Upgrade Large - ₱30");
		chkbxAmericanoAddOn5.setBounds(805, 100, 160, 25);
		chkbxAmericanoAddOn5.setBackground(new Color(222, 184, 135));
		frame.add(chkbxAmericanoAddOn5);

		// CAPPACCINO
		chkbxCappuccino = new JCheckBox("Cappuccino - ₱135");
		chkbxCappuccino.setBounds(25, 130, 150, 25);
		chkbxCappuccino.setBackground(new Color(222, 184, 135));
		frame.add(chkbxCappuccino);

		qtyCappuccino = new JTextField("1");
		qtyCappuccino.setBounds(180, 130, 40, 25);
		frame.add(qtyCappuccino);

		chkbxCappuccinoAddOn1 = new JCheckBox("Extra Shot - ₱30");
		chkbxCappuccinoAddOn1.setBounds(240, 130, 130, 25);
		chkbxCappuccinoAddOn1.setBackground(new Color(222, 184, 135));
		frame.add(chkbxCappuccinoAddOn1);

		chkbxCappuccinoAddOn2 = new JCheckBox("Extra Syrup - ₱30");
		chkbxCappuccinoAddOn2.setBounds(375, 130, 135, 25);
		chkbxCappuccinoAddOn2.setBackground(new Color(222, 184, 135));
		frame.add(chkbxCappuccinoAddOn2);

		chkbxCappuccinoAddOn3 = new JCheckBox("Whipped Cream - ₱35");
		chkbxCappuccinoAddOn3.setBounds(515, 130, 160, 25);
		chkbxCappuccinoAddOn3.setBackground(new Color(222, 184, 135));
		frame.add(chkbxCappuccinoAddOn3);

		chkbxCappuccinoAddOn4 = new JCheckBox("Extra Ice - ₱15");
		chkbxCappuccinoAddOn4.setBounds(680, 130, 120, 25);
		chkbxCappuccinoAddOn4.setBackground(new Color(222, 184, 135));
		frame.add(chkbxCappuccinoAddOn4);

		chkbxCappuccinoAddOn5 = new JCheckBox("Upgrade Large - ₱30");
		chkbxCappuccinoAddOn5.setBounds(805, 130, 160, 25);
		chkbxCappuccinoAddOn5.setBackground(new Color(222, 184, 135));
		frame.add(chkbxCappuccinoAddOn5);

		// CARAMEL
		chkbxCaramel = new JCheckBox("Caramel Macchiato - ₱160");
		chkbxCaramel.setBounds(25, 160, 180, 25);
		chkbxCaramel.setBackground(new Color(222, 184, 135));
		frame.add(chkbxCaramel);

		qtyCaramel = new JTextField("1");
		qtyCaramel.setBounds(210, 160, 40, 25);
		frame.add(qtyCaramel);

		chkbxCaramelAddOn1 = new JCheckBox("Extra Shot - ₱30");
		chkbxCaramelAddOn1.setBounds(260, 160, 130, 25);
		chkbxCaramelAddOn1.setBackground(new Color(222, 184, 135));
		frame.add(chkbxCaramelAddOn1);

		chkbxCaramelAddOn2 = new JCheckBox("Extra Syrup - ₱30");
		chkbxCaramelAddOn2.setBounds(395, 160, 135, 25);
		chkbxCaramelAddOn2.setBackground(new Color(222, 184, 135));
		frame.add(chkbxCaramelAddOn2);

		chkbxCaramelAddOn3 = new JCheckBox("Whipped Cream - ₱35");
		chkbxCaramelAddOn3.setBounds(535, 160, 160, 25);
		chkbxCaramelAddOn3.setBackground(new Color(222, 184, 135));
		frame.add(chkbxCaramelAddOn3);

		chkbxCaramelAddOn4 = new JCheckBox("Extra Ice - ₱15");
		chkbxCaramelAddOn4.setBounds(700, 160, 120, 25);
		chkbxCaramelAddOn4.setBackground(new Color(222, 184, 135));
		frame.add(chkbxCaramelAddOn4);

		chkbxCaramelAddOn5 = new JCheckBox("Upgrade Large - ₱30");
		chkbxCaramelAddOn5.setBounds(825, 160, 160, 25);
		chkbxCaramelAddOn5.setBackground(new Color(222, 184, 135));
		frame.add(chkbxCaramelAddOn5);

		// MOCHA
		chkbxMocha = new JCheckBox("Mocha - ₱175");
		chkbxMocha.setBounds(25, 190, 150, 25);
		chkbxMocha.setBackground(new Color(222, 184, 135));
		frame.add(chkbxMocha);

		qtyMocha = new JTextField("1");
		qtyMocha.setBounds(180, 190, 40, 25);
		frame.add(qtyMocha);

		chkbxMochaAddOn1 = new JCheckBox("Extra Shot - ₱30");
		chkbxMochaAddOn1.setBounds(240, 190, 130, 25);
		chkbxMochaAddOn1.setBackground(new Color(222, 184, 135));
		frame.add(chkbxMochaAddOn1);

		chkbxMochaAddOn2 = new JCheckBox("Extra Syrup - ₱30");
		chkbxMochaAddOn2.setBounds(375, 190, 135, 25);
		chkbxMochaAddOn2.setBackground(new Color(222, 184, 135));
		frame.add(chkbxMochaAddOn2);

		chkbxMochaAddOn3 = new JCheckBox("Whipped Cream - ₱35");
		chkbxMochaAddOn3.setBounds(515, 190, 160, 25);
		chkbxMochaAddOn3.setBackground(new Color(222, 184, 135));
		frame.add(chkbxMochaAddOn3);

		chkbxMochaAddOn4 = new JCheckBox("Extra Ice - ₱15");
		chkbxMochaAddOn4.setBounds(680, 190, 120, 25);
		chkbxMochaAddOn4.setBackground(new Color(222, 184, 135));
		frame.add(chkbxMochaAddOn4);

		chkbxMochaAddOn5 = new JCheckBox("Upgrade Large - ₱30");
		chkbxMochaAddOn5.setBounds(805, 190, 160, 25);
		chkbxMochaAddOn5.setBackground(new Color(222, 184, 135));
		frame.add(chkbxMochaAddOn5);

		// ===== NON COFFEE =====
		lblNonCoffee = new JLabel("NON-COFFEE MENU:");
		lblNonCoffee.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNonCoffee.setBounds(25, 240, 150, 25);
		frame.add(lblNonCoffee);

		// HOT CHOCOLATE
		chkbxHotChocolate = new JCheckBox("Hot Chocolate - ₱130");
		chkbxHotChocolate.setBounds(25, 270, 150, 25);
		chkbxHotChocolate.setBackground(new Color(222, 184, 135));
		frame.add(chkbxHotChocolate);

		qtyHotChocolate = new JTextField("1");
		qtyHotChocolate.setBounds(180, 270, 40, 25);
		frame.add(qtyHotChocolate);

		chkbxHotChocolateAddOn1 = new JCheckBox("Extra Shot - ₱30");
		chkbxHotChocolateAddOn1.setBounds(240, 270, 130, 25);
		chkbxHotChocolateAddOn1.setBackground(new Color(222, 184, 135));
		frame.add(chkbxHotChocolateAddOn1);

		chkbxHotChocolateAddOn2 = new JCheckBox("Extra Syrup - ₱30");
		chkbxHotChocolateAddOn2.setBounds(375, 270, 135, 25);
		chkbxHotChocolateAddOn2.setBackground(new Color(222, 184, 135));
		frame.add(chkbxHotChocolateAddOn2);

		chkbxHotChocolateAddOn3 = new JCheckBox("Whipped Cream - ₱35");
		chkbxHotChocolateAddOn3.setBounds(515, 270, 160, 25);
		chkbxHotChocolateAddOn3.setBackground(new Color(222, 184, 135));
		frame.add(chkbxHotChocolateAddOn3);

		chkbxHotChocolateAddOn4 = new JCheckBox("Extra Ice - ₱15");
		chkbxHotChocolateAddOn4.setBounds(680, 270, 120, 25);
		chkbxHotChocolateAddOn4.setBackground(new Color(222, 184, 135));
		frame.add(chkbxHotChocolateAddOn4);

		chkbxHotChocolateAddOn5 = new JCheckBox("Upgrade Large - ₱30");
		chkbxHotChocolateAddOn5.setBounds(805, 270, 160, 25);
		chkbxHotChocolateAddOn5.setBackground(new Color(222, 184, 135));
		frame.add(chkbxHotChocolateAddOn5);

		// MATCHA LATTE
		chkbxMatchaLatte = new JCheckBox("Matcha Latte - ₱135");
		chkbxMatchaLatte.setBounds(25, 300, 150, 25);
		chkbxMatchaLatte.setBackground(new Color(222, 184, 135));
		frame.add(chkbxMatchaLatte);

		qtyMatchaLatte = new JTextField("1");
		qtyMatchaLatte.setBounds(180, 300, 40, 25);
		frame.add(qtyMatchaLatte);

		chkbxMatchaLatteAddOn1 = new JCheckBox("Extra Shot - ₱30");
		chkbxMatchaLatteAddOn1.setBounds(240, 300, 130, 25);
		chkbxMatchaLatteAddOn1.setBackground(new Color(222, 184, 135));
		frame.add(chkbxMatchaLatteAddOn1);

		chkbxMatchaLatteAddOn2 = new JCheckBox("Extra Syrup - ₱30");
		chkbxMatchaLatteAddOn2.setBounds(375, 300, 135, 25);
		chkbxMatchaLatteAddOn2.setBackground(new Color(222, 184, 135));
		frame.add(chkbxMatchaLatteAddOn2);

		chkbxMatchaLatteAddOn3 = new JCheckBox("Whipped Cream - ₱35");
		chkbxMatchaLatteAddOn3.setBounds(515, 300, 160, 25);
		chkbxMatchaLatteAddOn3.setBackground(new Color(222, 184, 135));
		frame.add(chkbxMatchaLatteAddOn3);

		chkbxMatchaLatteAddOn4 = new JCheckBox("Extra Ice - ₱15");
		chkbxMatchaLatteAddOn4.setBounds(680, 300, 120, 25);
		chkbxMatchaLatteAddOn4.setBackground(new Color(222, 184, 135));
		frame.add(chkbxMatchaLatteAddOn4);

		chkbxMatchaLatteAddOn5 = new JCheckBox("Upgrade Large - ₱30");
		chkbxMatchaLatteAddOn5.setBounds(805, 300, 160, 25);
		chkbxMatchaLatteAddOn5.setBackground(new Color(222, 184, 135));
		frame.add(chkbxMatchaLatteAddOn5);

		// STRAWBERRY MILK
		chkbxStrawberryMilk = new JCheckBox("Strawberry Milk - ₱150");
		chkbxStrawberryMilk.setBounds(25, 330, 155, 25);
		chkbxStrawberryMilk.setBackground(new Color(222, 184, 135));
		frame.add(chkbxStrawberryMilk);

		qtyStrawberryMilk = new JTextField("1");
		qtyStrawberryMilk.setBounds(200, 330, 40, 25);
		frame.add(qtyStrawberryMilk);

		chkbxStrawberryMilkAddOn1 = new JCheckBox("Extra Shot - ₱30");
		chkbxStrawberryMilkAddOn1.setBounds(260, 330, 130, 25);
		chkbxStrawberryMilkAddOn1.setBackground(new Color(222, 184, 135));
		frame.add(chkbxStrawberryMilkAddOn1);

		chkbxStrawberryMilkAddOn2 = new JCheckBox("Extra Syrup - ₱30");
		chkbxStrawberryMilkAddOn2.setBounds(395, 330, 135, 25);
		chkbxStrawberryMilkAddOn2.setBackground(new Color(222, 184, 135));
		frame.add(chkbxStrawberryMilkAddOn2);

		chkbxStrawberryMilkAddOn3 = new JCheckBox("Whipped Cream - ₱35");
		chkbxStrawberryMilkAddOn3.setBounds(535, 330, 160, 25);
		chkbxStrawberryMilkAddOn3.setBackground(new Color(222, 184, 135));
		frame.add(chkbxStrawberryMilkAddOn3);

		chkbxStrawberryMilkAddOn4 = new JCheckBox("Extra Ice - ₱15");
		chkbxStrawberryMilkAddOn4.setBounds(700, 330, 120, 25);
		chkbxStrawberryMilkAddOn4.setBackground(new Color(222, 184, 135));
		frame.add(chkbxStrawberryMilkAddOn4);

		chkbxStrawberryMilkAddOn5 = new JCheckBox("Upgrade Large - ₱30");
		chkbxStrawberryMilkAddOn5.setBounds(825, 330, 160, 25);
		chkbxStrawberryMilkAddOn5.setBackground(new Color(222, 184, 135));
		frame.add(chkbxStrawberryMilkAddOn5);

		// FRESH LEMONADE
		chkbxFreshLemonade = new JCheckBox("Fresh Lemonade - ₱115");
		chkbxFreshLemonade.setBackground(new Color(222, 184, 135));
		chkbxFreshLemonade.setBounds(25, 360, 160, 25);
		frame.add(chkbxFreshLemonade);
		qtyFreshLemonade = new JTextField("1");
		qtyFreshLemonade.setBounds(190, 360, 40, 25);
		frame.add(qtyFreshLemonade);

		chkbxFreshLemonadeAddOn1 = new JCheckBox("Extra Shot - ₱30");
		chkbxFreshLemonadeAddOn1.setBackground(new Color(222, 184, 135));
		chkbxFreshLemonadeAddOn1.setBounds(680, 360, 120, 25);
		chkbxFreshLemonadeAddOn1.setBounds(240, 360, 130, 25);
		frame.add(chkbxFreshLemonadeAddOn1);

		chkbxFreshLemonadeAddOn2 = new JCheckBox("Extra Syrup - ₱30");
		chkbxFreshLemonadeAddOn2.setBounds(680, 360, 120, 25);
		chkbxFreshLemonadeAddOn2.setBackground(new Color(222, 184, 135));
		chkbxFreshLemonadeAddOn2.setBounds(375, 360, 135, 25);
		frame.add(chkbxFreshLemonadeAddOn2);

		chkbxFreshLemonadeAddOn3 = new JCheckBox("Whipped Cream - ₱35");
		chkbxFreshLemonadeAddOn3.setBounds(680, 360, 120, 25);
		chkbxFreshLemonadeAddOn3.setBackground(new Color(222, 184, 135));
		chkbxFreshLemonadeAddOn3.setBounds(515, 360, 160, 25);
		frame.add(chkbxFreshLemonadeAddOn3);

		chkbxFreshLemonadeAddOn4 = new JCheckBox("Extra Ice - ₱15");
		chkbxFreshLemonadeAddOn4.setBackground(new Color(222, 184, 135));
		chkbxFreshLemonadeAddOn4.setBounds(680, 360, 120, 25);
		frame.add(chkbxFreshLemonadeAddOn4);

		chkbxFreshLemonadeAddOn5 = new JCheckBox("Upgrade Large - ₱30");
		chkbxFreshLemonadeAddOn5.setBounds(805, 360, 160, 25);
		chkbxFreshLemonadeAddOn5.setBackground(new Color(222, 184, 135));
		frame.add(chkbxFreshLemonadeAddOn5);

		// ===== PASTRIES =====
		lblPastries = new JLabel("PASTRIES MENU:");
		lblPastries.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblPastries.setBackground(new Color(222, 184, 135));
		lblPastries.setBackground(new Color(222, 184, 135));
		lblPastries.setBounds(25, 400, 150, 25);
		frame.add(lblPastries);

		// CROISSANT
		chkbxCroissant = new JCheckBox("Croissant - ₱90");
		chkbxCroissant.setBounds(25, 420, 150, 25);
		chkbxCroissant.setBackground(new Color(222, 184, 135));
		chkbxCroissant.addActionListener(this);
		frame.add(chkbxCroissant);
		qtyCroissant = new JTextField("1");

		qtyCroissant.setBounds(225, 420, 40, 25);
		frame.add(qtyCroissant);

		// CHOCOLATE CROISSANT
		chkbxChocolateCroissant = new JCheckBox("Chocolate Croissant - ₱110");
		chkbxChocolateCroissant.setBounds(25, 450, 180, 25);
		chkbxChocolateCroissant.setBackground(new Color(222, 184, 135));
		chkbxChocolateCroissant.addActionListener(this);
		frame.add(chkbxChocolateCroissant);
		qtyChocolateCroissant = new JTextField("1");
		qtyChocolateCroissant.setBounds(225, 450, 40, 25);
		frame.add(qtyChocolateCroissant);

		// BLUEBERRY MUFFIN
		chkbxBlueberryMuffin = new JCheckBox("Blueberry Muffin - ₱115");
		chkbxBlueberryMuffin.setBounds(25, 480, 180, 25);
		chkbxBlueberryMuffin.setBackground(new Color(222, 184, 135));
		chkbxBlueberryMuffin.addActionListener(this);
		frame.add(chkbxBlueberryMuffin);
		qtyBlueberryMuffin = new JTextField("1");
		qtyBlueberryMuffin.setBounds(225, 480, 40, 25);
		frame.add(qtyBlueberryMuffin);

		// BANANA BREAD
		chkbxBananaBread = new JCheckBox("Banana Bread - ₱120");
		chkbxBananaBread.setBounds(25, 510, 150, 25);
		chkbxBananaBread.setBackground(new Color(222, 184, 135));
		chkbxBananaBread.addActionListener(this);
		frame.add(chkbxBananaBread);
		qtyBananaBread = new JTextField("1");
		qtyBananaBread.setBounds(225, 510, 40, 25);
		frame.add(qtyBananaBread);

		// CINNAMON ROLL
		chkbxCinnamonRoll = new JCheckBox("Cinnamon Roll - ₱110");
		chkbxCinnamonRoll.setBounds(25, 540, 150, 25);
		chkbxCinnamonRoll.setBackground(new Color(222, 184, 135));
		chkbxCinnamonRoll.addActionListener(this);
		frame.add(chkbxCinnamonRoll);
		qtyCinnamonRoll = new JTextField("1");
		qtyCinnamonRoll.setBounds(225, 540, 40, 25);
		frame.add(qtyCinnamonRoll);

		// ===== DESSERTS =====
		lblDesserts = new JLabel("DESSERTS MENU:");
		lblDesserts.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblDesserts.setBackground(new Color(222, 184, 135));
		lblDesserts.setBounds(300, 400, 150, 25);
		frame.add(lblDesserts);

		// CHEESECAKE
		chkbxCheesecake = new JCheckBox("Cheesecake - ₱115");
		chkbxCheesecake.setBounds(300, 420, 150, 25);
		chkbxCheesecake.setBackground(new Color(222, 184, 135));
		chkbxCheesecake.addActionListener(this);
		frame.add(chkbxCheesecake);
		qtyCheesecake = new JTextField("1");
		qtyCheesecake.setBounds(500, 420, 40, 25);
		frame.add(qtyCheesecake);

		// CHOCOLATE CAKE
		chkbxChocolateCake = new JCheckBox("Chocolate Cake - ₱150");
		chkbxChocolateCake.setBounds(300, 450, 180, 25);
		chkbxChocolateCake.setBackground(new Color(222, 184, 135));
		chkbxChocolateCake.addActionListener(this);
		frame.add(chkbxChocolateCake);
		qtyChocolateCake = new JTextField("1");
		qtyChocolateCake.setBounds(500, 450, 40, 25);
		frame.add(qtyChocolateCake);

		// BROWNIES
		chkbxBrownies = new JCheckBox("Brownies - ₱85");
		chkbxBrownies.setBounds(300, 480, 150, 25);
		chkbxBrownies.setBackground(new Color(222, 184, 135));
		chkbxBrownies.addActionListener(this);
		frame.add(chkbxBrownies);
		qtyBrownies = new JTextField("1");
		qtyBrownies.setBounds(500, 480, 40, 25);
		frame.add(qtyBrownies);

		// DONUT
		chkbxDonut = new JCheckBox("Donut - ₱60");
		chkbxDonut.setBounds(300, 510, 150, 25);
		chkbxDonut.setBackground(new Color(222, 184, 135));
		chkbxDonut.addActionListener(this);
		frame.add(chkbxDonut);
		qtyDonut = new JTextField("1");
		qtyDonut.setBounds(500, 510, 40, 25);
		frame.add(qtyDonut);

		// ICE CREAM
		chkbxIceCream = new JCheckBox("Ice Cream - ₱65");
		chkbxIceCream.setBounds(300, 540, 150, 25);
		chkbxIceCream.setBackground(new Color(222, 184, 135));
		chkbxIceCream.addActionListener(this);
		frame.add(chkbxIceCream);
		qtyIceCream = new JTextField("1");
		qtyIceCream.setBounds(500, 540, 40, 25);
		frame.add(qtyIceCream);

		// ===== ARRAY INITIALIZATION FOR GROUPINGS=====
		allCategoriesCheckboxes = new JCheckBox[] { chkbxEspresso, chkbxAmericano, chkbxCappuccino, chkbxCaramel,
				chkbxMocha, chkbxHotChocolate, chkbxMatchaLatte, chkbxStrawberryMilk, chkbxFreshLemonade,
				chkbxCroissant, chkbxChocolateCroissant, chkbxBlueberryMuffin, chkbxBananaBread, chkbxCinnamonRoll,
				chkbxCheesecake, chkbxChocolateCake, chkbxBrownies, chkbxDonut, chkbxIceCream };

		allAddOns = new JCheckBox[] { chkbxEspressoAddOn1, chkbxEspressoAddOn2, chkbxEspressoAddOn3,
				chkbxEspressoAddOn4, chkbxEspressoAddOn5, chkbxAmericanoAddOn1, chkbxAmericanoAddOn2,
				chkbxAmericanoAddOn3, chkbxAmericanoAddOn4, chkbxAmericanoAddOn5, chkbxCappuccinoAddOn1,
				chkbxCappuccinoAddOn2, chkbxCappuccinoAddOn3, chkbxCappuccinoAddOn4, chkbxCappuccinoAddOn5,
				chkbxCaramelAddOn1, chkbxCaramelAddOn2, chkbxCaramelAddOn3, chkbxCaramelAddOn4, chkbxCaramelAddOn5,
				chkbxMochaAddOn1, chkbxMochaAddOn2, chkbxMochaAddOn3, chkbxMochaAddOn4, chkbxMochaAddOn5,
				chkbxHotChocolateAddOn1, chkbxHotChocolateAddOn2, chkbxHotChocolateAddOn3, chkbxHotChocolateAddOn4,
				chkbxHotChocolateAddOn5, chkbxMatchaLatteAddOn1, chkbxMatchaLatteAddOn2, chkbxMatchaLatteAddOn3,
				chkbxMatchaLatteAddOn4, chkbxMatchaLatteAddOn5, chkbxStrawberryMilkAddOn1, chkbxStrawberryMilkAddOn2,
				chkbxStrawberryMilkAddOn3, chkbxStrawberryMilkAddOn4, chkbxStrawberryMilkAddOn5,
				chkbxFreshLemonadeAddOn1, chkbxFreshLemonadeAddOn2, chkbxFreshLemonadeAddOn3, chkbxFreshLemonadeAddOn4,
				chkbxFreshLemonadeAddOn5 };

		allQtyFields = new JTextField[] { qtyEspresso, qtyAmericano, qtyCappuccino, qtyCaramel, qtyMocha,
				qtyHotChocolate, qtyMatchaLatte, qtyStrawberryMilk, qtyFreshLemonade, qtyCroissant,
				qtyChocolateCroissant, qtyBlueberryMuffin, qtyBananaBread, qtyCinnamonRoll, qtyCheesecake,
				qtyChocolateCake, qtyBrownies, qtyDonut, qtyIceCream };

		// PREVENT CUSTOMER TO ENTER A LETTERS ON QUANTITY
		KeyAdapter numbersOnly = new KeyAdapter() {
			public void keyTyped(KeyEvent e) {
				char c = e.getKeyChar();
				if (Character.isLetter(c) && c != KeyEvent.VK_BACK_SPACE) {
					e.consume();
				}
			}
		};

		for (JTextField allQty : allQtyFields) {
			allQty.addKeyListener(numbersOnly);
		}

		// PLACE ORDER BUTTON
		btnPlaceOrder = new JButton("Place Order");
		btnPlaceOrder.setForeground(Color.white);
		btnPlaceOrder.setBounds(1000, 610, 150, 30);
		btnPlaceOrder.setBackground(new Color(0, 255, 0));
		frame.add(btnPlaceOrder);

		// CLEAR BUTTON
		btnClear = new JButton("Clear");
		btnClear.setBounds(1200, 610, 100, 30);
		btnClear.setForeground(Color.white);
		btnClear.setBackground(new Color(255, 0, 0));
		frame.add(btnClear);
		btnClear.addActionListener(e -> clearBtn());

		// ===== DISCOUNT LABEL =====
		lblDiscount = new JLabel("DISCOUNTS:");
		lblDiscount.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblDiscount.setBounds(25, 580, 150, 25);
		frame.add(lblDiscount);

		// ===== DISCOUNT RADIO BUTTONS =====
		rdbtnStudentDiscount = new JRadioButton("Student - 10%");
		rdbtnStudentDiscount.setBackground(new Color(222, 184, 135));
		rdbtnStudentDiscount.setBounds(25, 600, 125, 25);
		frame.add(rdbtnStudentDiscount);

		rdbtnSeniorDiscount = new JRadioButton("Senior - 20%");
		rdbtnSeniorDiscount.setBackground(new Color(222, 184, 135));
		rdbtnSeniorDiscount.setBounds(150, 600, 150, 25);
		frame.add(rdbtnSeniorDiscount);

		discountGroup = new ButtonGroup();
		discountGroup.add(rdbtnStudentDiscount);
		discountGroup.add(rdbtnSeniorDiscount);

		textArea = new JTextArea();
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		scrollPane = new JScrollPane(textArea);
		textArea.setEditable(false);
		scrollPane.setBounds(990, 50, 330, 550);
		frame.add(scrollPane);

		frame.getRootPane().setDefaultButton(btnPlaceOrder);

		attachActionListeners();

		frame.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		// IF ANY CHECKBOX (NOT PLACE ORDER) IS CLICKED
		if (e.getSource() != btnPlaceOrder) {
			disabledAddOns(); // immediately enable/disable add-ons
			return; // stop further processing
		}

		// VALIDATE QUANTITY FIELDS
		for (JTextField qtyField : allQtyFields) {
			if (qtyField.getText().trim().isEmpty()) {
				JOptionPane.showMessageDialog(frame, "Please Enter a Quantity, Thank you<3", "Error Message",
						JOptionPane.ERROR_MESSAGE);
				return;
			}
		}

		// PROCESS ORDER IF PLACE ORDER CLICKED
		if (e.getSource() == btnPlaceOrder) {
			boolean selection = false;
			for (JCheckBox chkBxOders : allCategoriesCheckboxes) {
				// CHECKS IF THERE'S A SELECTED ORDER
				if (chkBxOders.isSelected()) {
					selection = true;
					break;
				}
			}

			// VALIDATE THE SELECTION OF ORDER
			if (!selection) {
				JOptionPane.showMessageDialog(frame, "Please select at least one order, Thank you<3", "Error Message",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			// CONFIRMATION OF ORDER
			int response = JOptionPane.showConfirmDialog(frame, "Confirm order?", "Place order",
					JOptionPane.YES_NO_OPTION);
			if (response == JOptionPane.YES_OPTION) {
				textArea.setText("=========== WELCOME TO STARBUCKS ============\n");
				textArea.append(String.format("%-25s %5s %10s\n", "Item", "Qty", "Price"));
				textArea.append("--------------------------------------------\n");
				double total = 0;
				discount = 0;

				// ===== COFFEE =====
				if (chkbxEspresso.isSelected()) {
					int qty = Integer.parseInt(qtyEspresso.getText());
					double sub = 90 * qty;
					if (chkbxEspressoAddOn1.isSelected())
						sub += 30 * qty; // Extra Shot
					if (chkbxEspressoAddOn2.isSelected())
						sub += 30 * qty; // Extra Syrup
					if (chkbxEspressoAddOn3.isSelected())
						sub += 35 * qty; // Whipped Cream
					if (chkbxEspressoAddOn4.isSelected())
						sub += 15 * qty; // Extra Ice
					if (chkbxEspressoAddOn5.isSelected())
						sub += 30 * qty; // Upgrade to Large
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Espresso", qty, sub));
				}
				if (chkbxAmericano.isSelected()) {
					int qty = Integer.parseInt(qtyAmericano.getText());
					double sub = 110 * qty;
					if (chkbxAmericanoAddOn1.isSelected())
						sub += 30 * qty;
					if (chkbxAmericanoAddOn2.isSelected())
						sub += 30 * qty;
					if (chkbxAmericanoAddOn3.isSelected())
						sub += 35 * qty;
					if (chkbxAmericanoAddOn4.isSelected())
						sub += 15 * qty;
					if (chkbxAmericanoAddOn5.isSelected())
						sub += 30 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Americano", qty, sub));
				}
				if (chkbxCappuccino.isSelected()) {
					int qty = Integer.parseInt(qtyCappuccino.getText());
					double sub = 135 * qty;
					if (chkbxCappuccinoAddOn1.isSelected())
						sub += 30 * qty;
					if (chkbxCappuccinoAddOn2.isSelected())
						sub += 30 * qty;
					if (chkbxCappuccinoAddOn3.isSelected())
						sub += 35 * qty;
					if (chkbxCappuccinoAddOn4.isSelected())
						sub += 15 * qty;
					if (chkbxCappuccinoAddOn5.isSelected())
						sub += 30 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Cappuccino", qty, sub));
				}
				if (chkbxCaramel.isSelected()) {
					int qty = Integer.parseInt(qtyCaramel.getText());
					double sub = 160 * qty;
					if (chkbxCaramelAddOn1.isSelected())
						sub += 30 * qty;
					if (chkbxCaramelAddOn2.isSelected())
						sub += 30 * qty;
					if (chkbxCaramelAddOn3.isSelected())
						sub += 35 * qty;
					if (chkbxCaramelAddOn4.isSelected())
						sub += 15 * qty;
					if (chkbxCaramelAddOn5.isSelected())
						sub += 30 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Caramel Macchiato", qty, sub));
				}
				if (chkbxMocha.isSelected()) {
					int qty = Integer.parseInt(qtyMocha.getText());
					double sub = 175 * qty;
					if (chkbxMochaAddOn1.isSelected())
						sub += 30 * qty;
					if (chkbxMochaAddOn2.isSelected())
						sub += 30 * qty;
					if (chkbxMochaAddOn3.isSelected())
						sub += 35 * qty;
					if (chkbxMochaAddOn4.isSelected())
						sub += 15 * qty;
					if (chkbxMochaAddOn5.isSelected())
						sub += 30 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Mocha", qty, sub));
				}

				// ===== NON-COFFEE =====
				if (chkbxHotChocolate.isSelected()) {
					int qty = Integer.parseInt(qtyHotChocolate.getText());
					double sub = 130 * qty;
					if (chkbxHotChocolateAddOn1.isSelected())
						sub += 30 * qty;
					if (chkbxHotChocolateAddOn2.isSelected())
						sub += 30 * qty;
					if (chkbxHotChocolateAddOn3.isSelected())
						sub += 35 * qty;
					if (chkbxHotChocolateAddOn4.isSelected())
						sub += 15 * qty;
					if (chkbxHotChocolateAddOn5.isSelected())
						sub += 30 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Hot Chocolate", qty, sub));
				}
				if (chkbxMatchaLatte.isSelected()) {
					int qty = Integer.parseInt(qtyMatchaLatte.getText());
					double sub = 135 * qty;
					if (chkbxMatchaLatteAddOn1.isSelected())
						sub += 30 * qty;
					if (chkbxMatchaLatteAddOn2.isSelected())
						sub += 30 * qty;
					if (chkbxMatchaLatteAddOn3.isSelected())
						sub += 35 * qty;
					if (chkbxMatchaLatteAddOn4.isSelected())
						sub += 15 * qty;
					if (chkbxMatchaLatteAddOn5.isSelected())
						sub += 30 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Matcha Latte", qty, sub));
				}
				if (chkbxStrawberryMilk.isSelected()) {
					int qty = Integer.parseInt(qtyStrawberryMilk.getText());
					double sub = 150 * qty;
					if (chkbxStrawberryMilkAddOn1.isSelected())
						sub += 30 * qty;
					if (chkbxStrawberryMilkAddOn2.isSelected())
						sub += 30 * qty;
					if (chkbxStrawberryMilkAddOn3.isSelected())
						sub += 35 * qty;
					if (chkbxStrawberryMilkAddOn4.isSelected())
						sub += 15 * qty;
					if (chkbxStrawberryMilkAddOn5.isSelected())
						sub += 30 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Strawberry Milk", qty, sub));
				}
				if (chkbxFreshLemonade.isSelected()) {
					int qty = Integer.parseInt(qtyFreshLemonade.getText());
					double sub = 115 * qty;
					if (chkbxFreshLemonadeAddOn1.isSelected())
						sub += 30 * qty;
					if (chkbxFreshLemonadeAddOn2.isSelected())
						sub += 30 * qty;
					if (chkbxFreshLemonadeAddOn3.isSelected())
						sub += 35 * qty;
					if (chkbxFreshLemonadeAddOn4.isSelected())
						sub += 15 * qty;
					if (chkbxFreshLemonadeAddOn5.isSelected())
						sub += 30 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Fresh Lemonade", qty, sub));
				}

				// ===== PASTRIES =====
				if (chkbxCroissant.isSelected()) {
					int qty = Integer.parseInt(qtyCroissant.getText());
					double sub = 90 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Croissant", qty, sub));
				}
				if (chkbxChocolateCroissant.isSelected()) {
					int qty = Integer.parseInt(qtyChocolateCroissant.getText());
					double sub = 110 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Chocolate Croissant", qty, sub));
				}
				if (chkbxBlueberryMuffin.isSelected()) {
					int qty = Integer.parseInt(qtyBlueberryMuffin.getText());
					double sub = 115 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Blueberry Muffin", qty, sub));
				}
				if (chkbxBananaBread.isSelected()) {
					int qty = Integer.parseInt(qtyBananaBread.getText());
					double sub = 120 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Banana Bread", qty, sub));
				}
				if (chkbxCinnamonRoll.isSelected()) {
					int qty = Integer.parseInt(qtyCinnamonRoll.getText());
					double sub = 110 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Cinnamon Roll", qty, sub));
				}
				// ===== DESSERTS =====
				if (chkbxCheesecake.isSelected()) {
					int qty = Integer.parseInt(qtyCheesecake.getText());
					double sub = 115 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Cheesecake", qty, sub));
				}
				if (chkbxChocolateCake.isSelected()) {
					int qty = Integer.parseInt(qtyChocolateCake.getText());
					double sub = 150 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Chocolate Cake", qty, sub));
				}
				if (chkbxBrownies.isSelected()) {
					int qty = Integer.parseInt(qtyBrownies.getText());
					double sub = 85 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Brownies", qty, sub));
				}
				if (chkbxDonut.isSelected()) {
					int qty = Integer.parseInt(qtyDonut.getText());
					double sub = 60 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Donut", qty, sub));
				}
				if (chkbxIceCream.isSelected()) {
					int qty = Integer.parseInt(qtyIceCream.getText());
					double sub = 65 * qty;
					total += sub;
					textArea.append(String.format("%-25s %5d %10.2f\n", "Ice Cream", qty, sub));
				}

				// ===== DISCOUNT =====
				if (rdbtnStudentDiscount.isSelected()) {
					try {
						inputAge = JOptionPane.showInputDialog("Enter your age:");
						userAge = Integer.parseInt(inputAge);

						if (inputAge != null) {
							if (userAge > 0 && userAge <= 21) {
								JOptionPane.showMessageDialog(null, "Verification Success!", "Verification Message",
										JOptionPane.INFORMATION_MESSAGE);
								discount = total * 0.10;
								textArea.append("--------------------------------------------\n");
								textArea.append(String.format("%-30s %10.2f\n", "Subtotal:", total));
								if (discount > 0) {
									textArea.append(String.format("%-30s -%9.2f\n", "Discount:", discount));
								}
								textArea.append("--------------------------------------------\n");
								textArea.append(String.format("%-30s %10.2f\n", "TOTAL:", total - discount));
								textArea.append("============================================\n");
							} else {
								JOptionPane.showMessageDialog(null,
										"You're not Eligible for this Discount, you can choose the other one",
										"Verification Message", JOptionPane.INFORMATION_MESSAGE);
							}
						}
					} catch (NumberFormatException f) {
						JOptionPane.showMessageDialog(null, "Please enter a valid input, thank you<3", "Error Message",
								JOptionPane.ERROR_MESSAGE);
					}

				}

				else if (rdbtnSeniorDiscount.isSelected()) {
					try {
						inputAge = JOptionPane.showInputDialog("Enter your age:");
						userAge = Integer.parseInt(inputAge);

						if (inputAge != null) {
							if (userAge >= 60) {
								JOptionPane.showMessageDialog(null, "Verification Success!", "Verification Message",
										JOptionPane.INFORMATION_MESSAGE);
								discount = total * 0.20;
								textArea.append("--------------------------------------------\n");
								textArea.append(String.format("%-30s %10.2f\n", "Subtotal:", total));
								if (discount > 0) {
									textArea.append(String.format("%-30s -%9.2f\n", "Discount:", discount));
								}
								textArea.append("--------------------------------------------\n");
								textArea.append(String.format("%-30s %10.2f\n", "TOTAL:", total - discount));
								textArea.append("============================================\n");
							} else {
								JOptionPane.showMessageDialog(null,
										"You're not Eligible for this Discount, you can choose the other one",
										"Verification Message", JOptionPane.INFORMATION_MESSAGE);
							}
						}

					} catch (NumberFormatException f) {
						JOptionPane.showMessageDialog(null, "Please enter a valid input, thank you<3", "Error Message",
								JOptionPane.ERROR_MESSAGE);
					}

				}

			}

		}
	}

	// DISABLE ADD-ONS WHEN NO DRINKS ARE SELECTED
	private void disabledAddOns() {

		boolean drinksSelected = chkbxEspresso.isSelected() || chkbxAmericano.isSelected()
				|| chkbxCappuccino.isSelected() || chkbxCaramel.isSelected() || chkbxMocha.isSelected()
				|| chkbxHotChocolate.isSelected() || chkbxMatchaLatte.isSelected() || chkbxStrawberryMilk.isSelected()
				|| chkbxFreshLemonade.isSelected();

		for (JCheckBox addOn : allAddOns) {

			addOn.setEnabled(drinksSelected);

			if (!drinksSelected) {
				addOn.setSelected(false);
			}
		}
	}

	private void attachActionListeners() {
		for (JCheckBox chk : allCategoriesCheckboxes) {
			chk.addActionListener(this); // every checkbox updates add-ons instantly
		}
		btnPlaceOrder.addActionListener(this); // Place order button
	}

	private void clearBtn() {
		for (JCheckBox chkBxOders : allCategoriesCheckboxes)
			chkBxOders.setSelected(false);
		for (JCheckBox cbkBxAddOns : allAddOns)
			cbkBxAddOns.setSelected(false);
		for (JTextField allQty : allQtyFields)
			allQty.setText("1");
		discountGroup.clearSelection();
		textArea.setText("");
		disabledAddOns(); // RE-ENABLES THE ADD-ONS
	}

	public static void main(String[] args) {
		new CoffeeOrderingSystem();
	}
}
