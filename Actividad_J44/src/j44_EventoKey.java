import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class j44_EventoKey {
    public static void main(String[] args) {
        // 1. Creamos la ventana principal
        JFrame ventana = new JFrame("j44_EventoKey - Eventos de Teclado");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(400, 300);
        ventana.setLayout(new FlowLayout());
        ventana.setLocationRelativeTo(null);

        // 2. Creamos los componentes: dos campos de texto y dos etiquetas
        JTextField campoTexto1 = new JTextField(20);
        JLabel etiqueta1 = new JLabel("Escribe algo en el primer campo...");

        JTextField campoTexto2 = new JTextField(20);
        JLabel etiqueta2 = new JLabel("Escribe algo en el segundo campo...");

        // -----------------
        // 3. PROGRAMANDO EL KEYEVENT CON KeyAdapter
        // -----------------

        // Primer campo: cambia la primera etiqueta
        campoTexto1.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    etiqueta1.setText("¡Presionaste ENTER! Texto: " + campoTexto1.getText());
                } else {
                    String nombreTecla = KeyEvent.getKeyText(e.getKeyCode());
                    etiqueta1.setText("Tecla presionada: " + nombreTecla);
                }
            }
        });

        // Segundo campo: cambia la segunda etiqueta
        campoTexto2.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    etiqueta2.setText("¡Presionaste ENTER! Texto: " + campoTexto2.getText());
                } else {
                    String nombreTecla = KeyEvent.getKeyText(e.getKeyCode());
                    etiqueta2.setText("Tecla presionada: " + nombreTecla);
                }
            }
        });

        // 4. Añadimos los elementos a la ventana
        ventana.add(new JLabel("Escribe aquí:"));
        ventana.add(campoTexto1);
        ventana.add(etiqueta1);
        ventana.add(new JLabel("Y también aquí:"));
        ventana.add(campoTexto2);
        ventana.add(etiqueta2);

        // 5. Hacemos visible la ventana
        ventana.setVisible(true);
    }

    /*
    - El Componente Emisor (JTextField): caja de texto donde el usuario escribe.
        Para recibir las pulsaciones debe tener el foco (hacer clic dentro).
    - El Contrato (KeyListener / KeyAdapter): con KeyAdapter solo implementamos
        el método que necesitamos, en este caso keyPressed.
    - El Objeto del Evento (KeyEvent e): trae los detalles de la tecla física.
        Con e.getKeyCode() y constantes como KeyEvent.VK_ENTER sabemos qué
        tecla se pulsó.
    - getKeyText() traduce el código (por ejemplo 65) a la palabra "A".
    */
}