package view;

import dao.FuncionarioDAO;
import model.Funcionario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.util.List;

public class FuncionarioForm extends JFrame {
    private JTextField txtNombre, txtApellido, txtNumeroId, txtTelefono;
    private JButton btnGuardar, btnListar, btnEditar, btnEliminar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private int idSeleccionado = -1;

    public FuncionarioForm() {
        setTitle("Gestión de Funcionarios");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel de entrada
        JPanel panelEntrada = new JPanel(new GridLayout(6, 2));
        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtNumeroId = new JTextField();
        txtTelefono = new JTextField();
        btnGuardar = new JButton("Guardar");
        btnListar = new JButton("Listar");
        btnEditar = new JButton("Editar");
        btnEliminar = new JButton("Eliminar");

        panelEntrada.add(new JLabel("Nombres:"));
        panelEntrada.add(txtNombre);
        panelEntrada.add(new JLabel("Apellidos:"));
        panelEntrada.add(txtApellido);
        panelEntrada.add(new JLabel("Número ID:"));
        panelEntrada.add(txtNumeroId);
        panelEntrada.add(new JLabel("Teléfono:"));
        panelEntrada.add(txtTelefono);
        panelEntrada.add(btnGuardar);
        panelEntrada.add(btnListar);
        panelEntrada.add(btnEditar);
        panelEntrada.add(btnEliminar);

        add(panelEntrada, BorderLayout.NORTH);

        // Tabla
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombres", "Apellidos", "Número ID", "Teléfono"}, 0);
        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // Eventos
        btnGuardar.addActionListener(e -> guardarFuncionario());
        btnListar.addActionListener(e -> listarFuncionarios());
        btnEditar.addActionListener(e -> editarFuncionario());
        btnEliminar.addActionListener(e -> eliminarFuncionario());

        tabla.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    idSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
                    txtNombre.setText((String) modeloTabla.getValueAt(fila, 1));
                    txtApellido.setText((String) modeloTabla.getValueAt(fila, 2));
                    txtNumeroId.setText((String) modeloTabla.getValueAt(fila, 3));
                    txtTelefono.setText((String) modeloTabla.getValueAt(fila, 4));
                }
            }
        });

        setVisible(true);
    }

    private void guardarFuncionario() {
        Funcionario f = new Funcionario();
        f.setNombres(txtNombre.getText());
        f.setApellidos(txtApellido.getText());
        f.setNumeroId(txtNumeroId.getText());
        f.setTipoId("CC");
        f.setEstadoCivil("Soltero");
        f.setSexo("Masculino");
        f.setDireccion("Sin dirección");
        f.setTelefono(txtTelefono.getText());
        f.setFechaNacimiento(new Date());

        try {
            new FuncionarioDAO().insertar(f);
            JOptionPane.showMessageDialog(this, "Funcionario guardado correctamente.");
            limpiarCampos();
            listarFuncionarios();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void editarFuncionario() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un funcionario para editar.");
            return;
        }

        Funcionario f = new Funcionario();
        f.setId_funcionario(idSeleccionado);
        f.setNombres(txtNombre.getText());
        f.setApellidos(txtApellido.getText());
        f.setNumeroId(txtNumeroId.getText());
        f.setTelefono(txtTelefono.getText());

        try {
            new FuncionarioDAO().actualizar(f);
            JOptionPane.showMessageDialog(this, "Funcionario actualizado.");
            limpiarCampos();
            listarFuncionarios();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + ex.getMessage());
        }
    }

    private void eliminarFuncionario() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un funcionario para eliminar.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar este funcionario?");
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                new FuncionarioDAO().eliminar(idSeleccionado);
                JOptionPane.showMessageDialog(this, "Funcionario eliminado.");
                limpiarCampos();
                listarFuncionarios();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage());
            }
        }
    }

    private void listarFuncionarios() {
        try {
            List<Funcionario> lista = new FuncionarioDAO().listar();
            modeloTabla.setRowCount(0);
            for (Funcionario f : lista) {
                modeloTabla.addRow(new Object[]{
                    f.getId_funcionario(), f.getNombres(), f.getApellidos(), f.getNumeroId(), f.getTelefono()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al listar: " + ex.getMessage());
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtNumeroId.setText("");
        txtTelefono.setText("");
        idSeleccionado = -1;
    }
}