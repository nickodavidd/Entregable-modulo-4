package utils;

import org.testng.annotations.DataProvider;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DataProviderUtil {

    @DataProvider(name = "datosLogin")
    public static Iterator<Object[]> leerDatosLogin() throws Exception {
        List<Object[]> datos = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("src/test/resources/datos_login.csv"));
        String linea;
        reader.readLine(); // Saltar encabezado
        while ((linea = reader.readLine()) != null) {
            String[] partes = linea.split(",");
            datos.add(new Object[]{partes[0], partes[1]});
        }
        reader.close();
        return datos.iterator();
    }
}
