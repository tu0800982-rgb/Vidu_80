package view;

import java.awt.BorderLayout; // Chia 5 vùng ( Đông Tây Nam Bácw - Trung Tâm )
import java.awt.GridLayout; // Chia dạng lưới ( hàng x cột )

import javax.swing.JButton; // Nút bấm
import javax.swing.JFrame;  // Cửa sổ chính
import javax.swing.JPanel; // Khung chứa
import javax.swing.JTextField; // Ô nhập
import javax.swing.LookAndFeel;
import javax.swing.UIManager; // Chỉnh giao diện

public class MyCalculator extends JFrame { // Tạo class Kế thừa JFrame => chính là cửa sổ
public MyCalculator() {
	this.setTitle("My Calculator"); // Đặt tiêu đề
	
	this.setSize(300, 300); // kích thước cửa sổ ( 300x300)
	
	this.setLocationRelativeTo(null); // căn giữa màn hình
	
	this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //Bấm nút X(góc phải) là thoát chương trình
	
	JTextField jTextfield = new JTextField(50); // 50 là số cột
	JPanel jPanel_head = new JPanel();  // Tạo một khung chứa
	jPanel_head.setLayout(new BorderLayout()); // Dùng BorderLayout
	jPanel_head.add(jTextfield, BorderLayout.CENTER); // Đặt ô nhập vào giữa bảng điều khiển
	
	JButton jButton_0 = new JButton("0");
	JButton jButton_1 = new JButton("1");
	JButton jButton_2 = new JButton("2");
	JButton jButton_3 = new JButton("3");
	JButton jButton_4 = new JButton("4");
	JButton jButton_5 = new JButton("5");
	JButton jButton_6 = new JButton("6");
	JButton jButton_7 = new JButton("7");
	JButton jButton_8 = new JButton("8");
	JButton jButton_9 = new JButton("9");
	JButton jButton_cong = new JButton("+");
	JButton jButton_tru = new JButton("-");
	JButton jButton_nhan = new JButton("*");
	JButton jButton_chia = new JButton("/");
	JButton jButton_bang = new JButton("=");
	
	JPanel jPanel_buttons = new JPanel(); // Panel chứa toàn bộ button
	jPanel_buttons.setLayout(new GridLayout(5,3)); // chia thành 5 hàng, 3 cột ( đang add 15 nút, vừa đẹp )
	jPanel_buttons.add(jButton_0);
	jPanel_buttons.add(jButton_1);
	jPanel_buttons.add(jButton_2);
	jPanel_buttons.add(jButton_3);
	jPanel_buttons.add(jButton_4);
	jPanel_buttons.add(jButton_5);
	jPanel_buttons.add(jButton_6);
	jPanel_buttons.add(jButton_7);
	jPanel_buttons.add(jButton_8);
	jPanel_buttons.add(jButton_9);
	jPanel_buttons.add(jButton_cong);
	jPanel_buttons.add(jButton_tru);
	jPanel_buttons.add(jButton_nhan);
	jPanel_buttons.add(jButton_chia);
	jPanel_buttons.add(jButton_bang);
	
	this.setLayout(new BorderLayout()); // Layout tổng của cửa sổ ( layout: cách trình bày )
	this.add(jPanel_head, BorderLayout.NORTH); // ô nhập nằm trên 
	this.add(jPanel_buttons, BorderLayout.CENTER); // Nút nằm giữa
	
	this.setVisible(true); // Hiển thị cửa sổ
}
public static void main(String[] args) {
	 try {
	  // XÉT GIAO DIỆN	 
	  //    UIManager.setLookAndFeel("com.sun.java.swing.plaf.motif.MotifLookAndFeel");
	        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); // Làm giao diện giống Windows / Mac thay vì giao diện Java ( vì Java nó bị xấu )
	        new MyCalculator(); // Tạo cửa sổ và chạy chương trình
	    } catch (Exception ex) {
	        ex.printStackTrace(); // Nếu set giao diện lỗi, in lỗi ra bảng điều khiển
	    }
    }
}

/* JPanel : là một class trong Java, nó là một vật chứa, có thể 
chứa các thành phần khác trong một chương trình
*/