package gui;

import java.util.HashMap;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import entidades.Estudiante;

public class VentanaRegistros extends JFrame {

    public VentanaRegistros(HashMap<Integer, Estudiante> mapa) {
        
        setTitle("Lista de Estudiantes");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        setLocationRelativeTo(null); 
        
        JTextArea areaTexto = new JTextArea();
        areaTexto.setEditable(false); 
        
       
        String contenido = "=== ESTUDIANTES REGISTRADOS ===\n\n";
        
        for (Estudiante est : mapa.values()) {
            contenido += "ID: " + est.getDocumento() + "\n";
            contenido += "Nombre: " + est.getNombre() + "\n";
            contenido += "Promedio: " + est.getPromedio() + "\n";
            contenido += "----------------------------\n";
        }
        
        areaTexto.setText(contenido);

        
        JScrollPane scroll = new JScrollPane(areaTexto);
        add(scroll);
    }
}