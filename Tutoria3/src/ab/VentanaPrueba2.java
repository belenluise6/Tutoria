package ab;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class VentanaPrueba2 {
	    public static void main(String[] args) {
	    	JFrame ventana = new JFrame("Ventana de Prueba - Ramiro Sosa");
	    	ventana.setSize(350 ,200);
	    	ventana.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE);
	    	ventana.setLayout(null);
	    	
	    	JLabel bienvenida = new JLabel("Bienvenido a mi programa");
	    	bienvenida.setBounds(20, 20, 200, 20);
	        ventana.add(bienvenida);
	        
	       
	        JLabel nombre = new JLabel("Nombre:");
	        nombre.setBounds(20, 60, 70, 20);
	        ventana.add(nombre);
	     
	      
	        JTextField txtNombre = new JTextField();
	        txtNombre.setBounds(80, 60, 180, 20);
	        ventana.add(txtNombre);
	        
	        
	        JButton botonAceptar = new JButton("Aceptar");
	        botonAceptar.setBounds(100, 110, 120, 30);
	        ventana.add(botonAceptar);
	        
	        botonAceptar.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	        String nombreIngresado = txtNombre.getText();
	        System.out.println("Nombre ingresado: " + nombreIngresado);
	     }
	});
	        ventana.setVisible(true);
	   }
   }




	        
	        
	       
	        
	      
	       
	      