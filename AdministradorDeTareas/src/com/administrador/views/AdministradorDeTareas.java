package com.administrador.views;

import com.administrador.models.Tarea;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class AdministradorDeTareas {

    private JFrame frame;
    private JTextField tareaTextField;
    private JList<String> listaTareas;
    private DefaultListModel<String> modeloLista;
    private ArrayList<Tarea> tareas;

    public AdministradorDeTareas() {
        tareas = new ArrayList<>();
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 450, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(new BorderLayout());

        // Panel para la entrada y botones
        JPanel panelEntrada = new JPanel();
        frame.getContentPane().add(panelEntrada, BorderLayout.NORTH);

        tareaTextField = new JTextField();
        panelEntrada.add(tareaTextField);
        tareaTextField.setColumns(20);

        JButton btnAgregarTarea = new JButton("Agregar Tarea");
        panelEntrada.add(btnAgregarTarea);

        JButton btnEliminarTarea = new JButton("Eliminar Tarea");
        panelEntrada.add(btnEliminarTarea);

        JButton btnMarcarCompletada = new JButton("Marcar Completada");
        panelEntrada.add(btnMarcarCompletada);

        // Lista de tareas
        modeloLista = new DefaultListModel<>();
        listaTareas = new JList<>(modeloLista);
        JScrollPane scrollPane = new JScrollPane(listaTareas);
        frame.getContentPane().add(scrollPane, BorderLayout.CENTER);

        // Acción para agregar tarea
        btnAgregarTarea.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nombreTarea = tareaTextField.getText().trim();
                if (!nombreTarea.isEmpty()) {
                    Tarea tarea = new Tarea(nombreTarea);
                    tareas.add(tarea);
                    modeloLista.addElement(tarea.toString());
                    tareaTextField.setText("");  // Limpiar campo de texto
                }
            }
        });

        // Acción para eliminar tarea
        btnEliminarTarea.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int index = listaTareas.getSelectedIndex();
                if (index != -1) {
                    tareas.remove(index);
                    modeloLista.remove(index);
                }
            }
        });

        // Acción para marcar tarea como completada
        btnMarcarCompletada.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int index = listaTareas.getSelectedIndex();
                if (index != -1) {
                    Tarea tarea = tareas.get(index);
                    tarea.marcarComoCompletada();
                    modeloLista.set(index, tarea.toString());  // Actualizar la lista
                }
            }
        });
    }

    public JFrame getFrame() {
        return frame;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                try {
                    AdministradorDeTareas window = new AdministradorDeTareas();
                    window.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
