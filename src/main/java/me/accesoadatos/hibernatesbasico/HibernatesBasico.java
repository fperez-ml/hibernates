/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package me.accesoadatos.hibernatesbasico;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;


import java.util.logging.Logger;
import me.accesoadatos.hibernatesbasico.model.Alumno;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 *
 * @author Fperez
 */
public class HibernatesBasico {
    private static final Logger LOGGER = Logger.getLogger(HibernatesBasico.class.getName());
    private static final Path DATOS = Paths.get("datos/alumnos.csv");

    public static void main(String[] args) {
        // Load configuration and build SessionFactory
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        // Si no es faciltiado un fichero CSV, entonces tomamos los datos del proyecto
        Path ruta = (args.length > 0 ) ? Paths.get(args[0]) : DATOS;
        
        File fichero = new File(ruta.toString());
        
        ArrayList<Alumno> alumnos = leerAlumnosDesdeCsv(fichero.getAbsolutePath());

        Transaction transanction = null;
        try (Session session = factory.openSession()) {
            transanction = session.beginTransaction();

            for (Alumno alumno : alumnos) {
                session.save(alumno);
                System.out.println(String.format("Guardado el estudiante: %s", alumno.toString())
                );
            }
            transanction.commit();

        } catch (Exception e) {
            String msg = String.format("ERROR!: ", e.getMessage());
            LOGGER.severe(msg);
        }

    };

    private static ArrayList<Alumno> leerAlumnosDesdeCsv(String filePath) {
        ArrayList<Alumno> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String linea;
            boolean esCabecera = true;

            while ((linea = br.readLine()) != null) {
                // Skip header row and blank lines
                if (esCabecera) {
                    esCabecera = false;
                    continue;
                }
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] campos = linea.split(",");
                if (campos.length >= 3) {
                    String nombre = campos[0].trim();
                    String apellido = campos[1].trim();
                    String correoElectronico = campos[2].trim();
                    lista.add(new Alumno(nombre, apellido, correoElectronico));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
}
