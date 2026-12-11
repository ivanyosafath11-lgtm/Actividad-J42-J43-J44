import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class j42_EventoSimple {
    public static void main(String[] args) {
        // 1. Creamos la ventana principal (JFrame)
        JFrame ventana = new JFrame("j42_EventoSimple");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(350, 250);
        ventana.setLayout(new FlowLayout()); // Organiza los elementos en orden

        // 2. Creamos los componentes visuales (dos botones y dos etiquetas)
        JButton boton1 = new JButton("¡Haz clic aquí!");
        JLabel etiqueta1 = new JLabel("Esperando tu acción en el botón 1...");

        JButton boton2 = new JButton("¡Haz clic aquí también!");
        JLabel etiqueta2 = new JLabel("Esperando tu acción en el botón 2...");

        // --------------------------------------------------------------------
        // 3. PROGRAMANDO LOS EVENTOS
        // --------------------------------------------------------------------

        // Primer botón: cambia la primera etiqueta
        boton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                etiqueta1.setText("El botón 1 fue presionado.");
            }
        });

        // Segundo botón: cambia la segunda etiqueta
        boton2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                etiqueta2.setText("El botón 2 fue presionado.");
            }
        });

        // 4. Añadimos los botones y las etiquetas a la ventana
        ventana.add(boton1);
        ventana.add(etiqueta1);
        ventana.add(boton2);
        ventana.add(etiqueta2);

        // 5. Hacemos visible la ventana en la pantalla
        ventana.setVisible(true);
        ventana.setLocationRelativeTo(null);
    }
}