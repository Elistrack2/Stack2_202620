import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Principal {
    private JPanel panel;
    private JTextField txtnumero;
    private JComboBox cboPlato;
    private JButton btnregistrar;
    private JTextArea txtpedidos;
    private JSpinner spicantidad;
    private JButton btnfinalizar;
    private JTextArea txtConcluidos;
    private JButton butaumentar;

    private cola pedidos=new cola();
    private cola culminados=new cola();
    private int contador=1;
    public Principal() {
        SpinnerNumberModel snm=new SpinnerNumberModel(1,1,20,1);
        txtnumero.setText("orden no. "+contador);
        btnregistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String plato=cboPlato.getSelectedItem().toString();
                int cant=Integer.parseInt(spicantidad.getValue().toString());
                pedido OBJ=new pedido(txtnumero.getText(),plato,cant);
                pedidos.encolar(OBJ);
                JOptionPane.showMessageDialog(null,"pedido regristrado");
                txtpedidos.setText(pedidos.mostrarelementos());
                txtnumero.setText("orden no."+(++contador));
            }
        });
        btnfinalizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    pedido atendido=pedidos.desencolocar();
                    culminados.encolar(atendido);
                    txtpedidos.setText(pedidos.mostrarelementos());
                    txtConcluidos.setText(culminados.mostrarelementos());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,ex.getMessage());
                }
            }
        });
        butaumentar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Principal");
        frame.setContentPane(new Principal().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
