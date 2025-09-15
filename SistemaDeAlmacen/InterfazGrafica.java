package almacen;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InterfazGrafica {
    private JFrame frame;
    private JButton agregarBtn;
    private JButton quitarBtn;
    private Inventario inventario;

    public InterfazGrafica() {
        frame = new JFrame("Sistema de Almacén");
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        inventario = new Inventario();

        agregarBtn = new JButton("Agregar Producto");
        quitarBtn = new JButton("Quitar Producto");

        agregarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Producto p = new Producto("Producto1", 10, 15.0);  // Ejemplo de producto
                inventario.agregarProducto(p);
                JOptionPane.showMessageDialog(frame, "Producto agregado");
            }
        });

        quitarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventario.quitarProducto("Producto1");  // Ejemplo de quitar producto por nombre
                JOptionPane.showMessageDialog(frame, "Producto quitado");
            }
        });

        frame.add(agregarBtn);
        frame.add(quitarBtn);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new InterfazGrafica();
    }
}
