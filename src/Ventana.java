import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel principal;
    private JTabbedPane tabbedPane1;
    private JTextField txtPlaca;
    private JTextField txtModelo;
    private JComboBox cboMarca;
    private JSpinner spAnio;
    private JButton btnReset;
    private JButton btnAgregar;
    private JTextArea txtListado;
    private JButton btnListado;
    private JButton btnPagar;
    private JLabel lblPago;

    private ColaAutos autos= new ColaAutos();

    public Ventana(){
        //Fijar Valores
        spAnio.setModel(new SpinnerNumberModel(2025,1950,2026,1));

        //Booton de reseteo a datos vacios
        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtPlaca.setText("");
                txtModelo.setText("");
                cboMarca.setSelectedIndex(0);

            }
        });

        //Guardado de la información
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String placa=txtPlaca.getText();
                String marca=cboMarca.getSelectedItem().toString();
                String modelo=txtModelo.getText();
                //Pasar de int a String del spiner
                int anio=Integer.parseInt(spAnio.getValue().toString());
                //Creción del objeto
                Auto a=new Auto(placa,marca,modelo,anio);
                autos.encolar(a);
                //Mensaje para el usuario
                JOptionPane.showMessageDialog(null,"Se agrego correctamente un auto");
            }
        });

        //Boton para ver la lista de autos
        btnListado.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtListado.setText(autos.toString());
            }
        });


        btnPagar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {

                    Auto actual = autos.desencolar();
                    float pago = 0;
                    if (actual.getAnio() >= 200)
                        pago = 50.49f;
                    else
                        pago = 120.99f;
                    lblPago.setText("Por el " + actual.toString() + " Se debe pagar " + pago);
                    txtListado.setText(autos.toString());
                } catch (Exception ex){
                    JOptionPane.showMessageDialog(null,ex.getMessage());
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
