/* Da acceso a todos los componentes visuales que ves y
tocas en una ventana, como los marcos (JFrame), botones
(JButton), casillas de verificación (JCheckBox), etiquetas
de texto (JLabel), etc.
*/
import javax.swing.*;

/* AWT (Abstract Window Toolkit) es la librería gráfica base.
Proporciona las herramientas de soporte visual y de diseño,
como los administradores de diseño (FlowLayout), colores,
fuentes y gráficos.
 */
import java.awt.*;

// Objeto del evento para componentes de selección (casillas, menús).
import java.awt.event.ItemEvent;

// Interfaz para los eventos de cambio de estado de un componente de selección.
import java.awt.event.ItemListener;

public class j43_EventoItem {
    public static void main(String[] args) {
        // 1. Creamos la ventana principal
        JFrame ventana = new JFrame("j43_EventoItem - Selección de Estado");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(350, 250);
        ventana.setLayout(new FlowLayout());
        ventana.setLocationRelativeTo(null); // centra la ventana

        // 2. Creamos los componentes: dos casillas de verificación y dos etiquetas
        JCheckBox casilla1 = new JCheckBox("Suscribirse al boletín de noticias");
        JLabel etiqueta1 = new JLabel("Estado: No suscrito");

        JCheckBox casilla2 = new JCheckBox("Recibir ofertas por correo");
        JLabel etiqueta2 = new JLabel("Ofertas: Desactivadas");

        // --------------------
        // 3. PROGRAMANDO EL ITEMEVENT CON ItemListener
        // --------------------

        // Primera casilla: cambia la primera etiqueta
        casilla1.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    etiqueta1.setText("Estado: ¡Suscrito con éxito!");
                } else {
                    etiqueta1.setText("Estado: No suscrito");
                }
            }
        });

        // Segunda casilla: cambia la segunda etiqueta
        casilla2.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    etiqueta2.setText("Ofertas: ¡Activadas!");
                } else {
                    etiqueta2.setText("Ofertas: Desactivadas");
                }
            }
        });

        // 4. Añadimos los elementos a la ventana
        ventana.add(casilla1);
        ventana.add(etiqueta1);
        ventana.add(casilla2);
        ventana.add(etiqueta2);

        // 5. Hacemos visible la ventana
        ventana.setVisible(true);
    }
}