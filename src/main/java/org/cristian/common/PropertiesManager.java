package org.cristian.common;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

// Con esta clase podemos leer el archivo application.properties.
public class PropertiesManager implements IConfigReader{
    Properties props = new Properties(); // Nos permite leer el archivo application.properties.

    public PropertiesManager(String fileName){
        // try with resources.
        try(InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName)){
            // Con esta sección confirmamos si no se pudo leer el archivo.
            if(inputStream == null){
                throw  new RuntimeException("Error: No se encontró el archivo.");
            }
            props.load(inputStream);
        }catch (IOException e){
            System.out.println("Error crítico al leer las propiedades: " + e.getMessage());
        }
    }

    @Override
    public String getString(String key) {
        return props.getProperty(key);
    }

    @Override
    public int getInt(String key) {
        return Integer.parseInt(props.getProperty(key));
    }

    @Override
    public boolean getBoolean(String key) {
        return Boolean.parseBoolean(props.getProperty(key));
    }
}
