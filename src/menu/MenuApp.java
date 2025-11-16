package menu;
//importamos swing para la interfaz grafica y awt para el diseño.
import javax.swing.*;// JFrame, JPanel, JButton, JLabel, JOptionPane
import java.awt.*;// FlowLayout, GridLayout
import java.awt.event.*;// ActionListener, ActionEvent

public class MenuApp {
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Menú");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// Cerrar la aplicación al cerrar la ventana
        ventana.setSize(400, 300);// Tamaño de la ventana
        ventana.setLayout(new FlowLayout());// Diseño de la ventana
        ventana.setLocationRelativeTo(null);// Centrar la ventana en la pantalla

        // Crear la barra de menú
        JMenuBar barraMenu = new JMenuBar();

        // Crear Menus principales
        JMenu menuArchivo = new JMenu("Archivo");
        JMenu menuEditar = new JMenu("Editar");
        JMenu menuVer = new JMenu("Ver");

        // Crear Items para el menú Archivo
        JMenuItem itemNuevo = new JMenuItem("Nuevo");
        JMenuItem itemAbrir = new JMenuItem("Abrir");
        JMenuItem itemGuardar = new JMenuItem("Guardar");
        JMenuItem itemGuardarComo = new JMenuItem("Guardar Como...");
        JMenuItem itemImprimir = new JMenuItem("Imprimir");
        JMenuItem itemSalir = new JMenuItem("Salir");

        //Añadir los items al menú Archivo
        menuArchivo.add(itemNuevo);
        menuArchivo.add(itemAbrir);
        menuArchivo.add(itemGuardar);
        menuArchivo.add(itemGuardarComo);
        menuArchivo.addSeparator();// Separador entre opciones
        menuArchivo.add(itemImprimir);
        menuArchivo.addSeparator();// Separador entre opciones
        menuArchivo.add(itemSalir);

        // Crear Items para el menú Editar
        JMenuItem itemDeshacer = new JMenuItem("Deshacer");
        JMenuItem itemRehacer = new JMenuItem("Rehacer");
        JMenuItem itemCortar = new JMenuItem("Cortar");
        JMenuItem itemCopiar = new JMenuItem("Copiar");
        JMenuItem itemPegar = new JMenuItem("Pegar");
        JMenuItem itemBuscar = new JMenuItem("Buscar");

        //Añadir los items al menú Editar
        menuEditar.add(itemDeshacer);
        menuEditar.add(itemRehacer);
        menuEditar.addSeparator();// Separador entre opciones
        menuEditar.add(itemCortar);
        menuEditar.add(itemCopiar);
        menuEditar.addSeparator();
        menuEditar.add(itemPegar);
        menuEditar.addSeparator();
        menuEditar.add(itemBuscar);

        // Crear Items para el menú Ver
        JMenuItem itemPantallaCompleta = new JMenuItem("Pantalla Completa");
        JMenuItem item100Porciento = new JMenuItem("100%");
        JMenuItem item50Porciento = new JMenuItem("50%");

        //Añadir los items al menú Ver
        menuVer.add(itemPantallaCompleta);
        menuVer.add(item100Porciento);
        menuVer.add(item50Porciento);

        // Añadir Menús a la barra de menú
        barraMenu.add(menuArchivo);
        barraMenu.add(menuEditar);
        barraMenu.add(menuVer);

        // Añadir la barra de menú a la ventana !!IMPORTANTE!!
        ventana.setJMenuBar(barraMenu);

        // Hacer visible la ventana
        ventana.setVisible(true);
    }
}
