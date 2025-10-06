package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PaulCarlosApplication {

	public static void main(String[] args) {
		//Codigo para cargar los valores del archivo .env sobre el archivo application.properties
		Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
		dotenv.entries().forEach(entry ->
				System.setProperty(entry.getKey(), entry.getValue())
		);
		SpringApplication.run(PaulCarlosApplication.class, args);
	}

}
