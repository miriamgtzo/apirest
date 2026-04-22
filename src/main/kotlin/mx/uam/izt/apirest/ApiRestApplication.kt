package mx.uam.izt.apirest

import io.github.cdimascio.dotenv.Dotenv
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.web.config.EnableSpringDataWebSupport
import org.springframework.data.web.config.EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO

/**
 * Clase principal que arranca la aplicación Spring Boot.
 *
 * Esta clase está marcada con la anotación [@SpringBootApplication], lo que indica que es la clase principal
 * de la aplicación. Se encarga de iniciar el contexto de Spring Boot y cargar las configuraciones necesarias.
 */
@SpringBootApplication
@EnableSpringDataWebSupport(pageSerializationMode = VIA_DTO)
class ApiRestApplication

/**
 * Método principal que ejecuta la aplicación Spring Boot.
 *
 * Este método carga las variables de entorno desde un archivo `.env` utilizando la librería [Dotenv].
 * Luego, establece las variables de entorno como propiedades del sistema y finalmente arranca la aplicación
 * usando [runApplication] de Spring Boot.
 *
 * @param args Los argumentos de línea de comandos que pueden ser pasados al iniciar la aplicación.
 */
fun main(args: Array<String>) {
    // Cargar variables del .env
    try {
        val dotenv = Dotenv.load()
        dotenv.entries().forEach { System.setProperty(it.key, it.value) }
    } catch(e: Exception) {
        println("Archivo .env no existe")
    }

    // Ejecutar la aplicación Spring Boot
    runApplication<ApiRestApplication>(*args)
}