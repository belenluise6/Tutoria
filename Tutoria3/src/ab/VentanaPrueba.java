package ab;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class VentanaPrueba {
	 public static void main(String[] args) {
	 JFrame ventana = new JFrame("Ventana de Prueba - Ramiro Sosa");
	 ventana.setSize(350, 200);
	 ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	 ventana.setLayout(null);
	  
	 JLabel bienvenida = new JLabel("Bienvenido a mi programa");
	 bienvenida.setBounds(20, 20, 200, 20);
	 ventana.add(bienvenida);
	 JLabel nombre = new JLabel("Nombre:");
	 nombre.setBounds(20, 60, 70, 20);
	 ventana.add(nombre);
	 JTextField cajaNombre = new JTextField();
	 cajaNombre.setBounds(80, 60, 180, 20);
	 ventana.add(cajaNombre);
	 JButton botonAceptar = new JButton("Aceptar");
	 botonAceptar.setBounds(100, 110, 120, 30);
	 ventana.add(botonAceptar);
	  
	 ventana.setVisible(true);
  }
}



