package nexogest.controlador;

import java.awt.BorderLayout;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import nexogest.vista.ClientesView;
import nexogest.vista.MenuPrincipalView;
import nexogest.vista.ProductosView;
import nexogest.vista.SucursalesView;
import nexogest.vista.VendedoresView;
import nexogest.vista.VentasView;
import nexogest.vista.util.PanelAdaptable;

/**
 * @author aaval
 */
public class MenuPrincipalController {
  private MenuPrincipalView vistaMenu;

  public MenuPrincipalController(MenuPrincipalView vistaMenu) {
    this.vistaMenu = vistaMenu;
    vistaMenu.btnInicio.addActionListener(e -> mostrarInicio());
    vistaMenu.btnSalir.addActionListener(e -> ejecutarLogout());
    vistaMenu.addWindowListener(
        new java.awt.event.WindowAdapter() {
          @Override
          public void windowClosing(java.awt.event.WindowEvent e) {
            ejecutarLogout();
          }
        });
    mostrarInicio();
  }

  private void abrirProductos() {
    ProductosView panel = new ProductosView();

    ProductoController controlador = new ProductoController(panel);

    mostrarPanel(panel);
  }

  private void abrirVendedores() {
    VendedoresView panel = new VendedoresView();

    VendedorController controlador = new VendedorController(panel);

    mostrarPanel(panel);
  }

  private void abrirSucursales() {
    SucursalesView panel = new SucursalesView();

    SucursalController controlador = new SucursalController(panel);

    mostrarPanel(panel);
  }

  private void abrirClientes() {
    ClientesView panel = new ClientesView();

    ClienteController controlador = new ClienteController(panel);

    mostrarPanel(panel);
  }

  private void abrirVentas() {
    VentasView panel = new VentasView();
    VentaController controlador = new VentaController(panel);
    mostrarPanel(panel);
  }

  private void mostrarPanel(JPanel panel) {
    vistaMenu.pEscritorio.removeAll();
    vistaMenu.pEscritorio.setLayout(new BorderLayout());
    javax.swing.JPanel contenido = new PanelAdaptable(panel);
    javax.swing.JScrollPane desplazamiento = new javax.swing.JScrollPane(contenido);
    desplazamiento.setBorder(javax.swing.BorderFactory.createEmptyBorder());
    desplazamiento.setHorizontalScrollBarPolicy(
        javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    desplazamiento.getVerticalScrollBar().setUnitIncrement(18);
    vistaMenu.pEscritorio.add(desplazamiento, BorderLayout.CENTER);
    nexogest.tema.TemaVisual.aplicar(vistaMenu);
    vistaMenu.pEscritorio.revalidate();
    vistaMenu.pEscritorio.repaint();
  }

  private void mostrarInicio() {
    nexogest.vista.InicioView inicio = new nexogest.vista.InicioView();
    inicio.btnProductos.addActionListener(e -> abrirProductos());
    inicio.btnClientes.addActionListener(e -> abrirClientes());
    inicio.btnVendedores.addActionListener(e -> abrirVendedores());
    inicio.btnSucursales.addActionListener(e -> abrirSucursales());
    inicio.btnVentas.addActionListener(e -> abrirVentas());
    mostrarPanel(inicio);
  }

  public void ejecutarLogout() {
    int respuesta =
        JOptionPane.showConfirmDialog(
            vistaMenu, "¿Desea salir del sistema?", "Confirmar salida", JOptionPane.YES_NO_OPTION);
    if (respuesta == JOptionPane.YES_OPTION) {
      vistaMenu.dispose();
      System.exit(0);
    }
  }
}
