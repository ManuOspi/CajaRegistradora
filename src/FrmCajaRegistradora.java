import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

public class FrmCajaRegistradora extends JFrame {

    private JTextField txtDevuelta;
    private JTable tblCaja;

    private int[] denominaciones = {20000, 10000, 2000, 1000, 500, 200, 50};
    private int[] existencias = new int[denominaciones.length];

    private String[] encabezados = {"Denominación", "Presentación", "Cantidad requerida"};

    public FrmCajaRegistradora() {

        setTitle("Caja Registradora");
        setSize(600, 400);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTitulo = new JLabel("CÁLCULO DE DEVUELTA");
        lblTitulo.setBounds(200, 10, 200, 25);
        add(lblTitulo);

        JLabel lblDevuelta = new JLabel("Valor de la devuelta:");
        lblDevuelta.setBounds(50, 50, 150, 25);
        add(lblDevuelta);

        txtDevuelta = new JTextField();
        txtDevuelta.setBounds(200, 50, 150, 25);
        add(txtDevuelta);

        JButton btnExistencias = new JButton("Ingresar Existencias");
        btnExistencias.setBounds(50, 90, 180, 30);
        add(btnExistencias);

        JButton btnCalcular = new JButton("Calcular Devuelta");
        btnCalcular.setBounds(250, 90, 180, 30);
        add(btnCalcular);

        tblCaja = new JTable();
        JScrollPane spTabla = new JScrollPane(tblCaja);
        spTabla.setBounds(50, 140, 480, 180);
        add(spTabla);

        tblCaja.setModel(new DefaultTableModel(null, encabezados));

        // EVENTOS
        btnExistencias.addActionListener(e -> ingresarExistencias());
        btnCalcular.addActionListener(e -> calcularDevuelta());
    }

    private void ingresarExistencias() {

        for (int i = 0; i < denominaciones.length; i++) {

            String dato = JOptionPane.showInputDialog(
                    "Ingrese cantidad disponible de $" + denominaciones[i]);

            existencias[i] = Integer.parseInt(dato);
        }

        JOptionPane.showMessageDialog(null, "Existencias registradas correctamente");
    }

    private void calcularDevuelta() {

        int devuelta = Integer.parseInt(txtDevuelta.getText());

        String[][] datos = new String[denominaciones.length][3];

        for (int i = 0; i < denominaciones.length; i++) {

            int cantidadUsada = 0;

            if (devuelta >= denominaciones[i]) {

                int necesaria = devuelta / denominaciones[i];

                if (necesaria <= existencias[i]) {
                    cantidadUsada = necesaria;
                } else {
                    cantidadUsada = existencias[i];
                }

                devuelta = devuelta - (cantidadUsada * denominaciones[i]);
            }

            String tipo;
            if (denominaciones[i] >= 1000) {
                tipo = "Billete";
            } else {
                tipo = "Moneda";
            }

            datos[i][0] = "$ " + denominaciones[i];
            datos[i][1] = tipo;
            datos[i][2] = String.valueOf(cantidadUsada);
        }

        DefaultTableModel dtm = new DefaultTableModel(datos, encabezados);
        tblCaja.setModel(dtm);

        if (devuelta > 0) {
            JOptionPane.showMessageDialog(null,
                    "No hay suficiente dinero para completar la devuelta.");
        }
    }
}