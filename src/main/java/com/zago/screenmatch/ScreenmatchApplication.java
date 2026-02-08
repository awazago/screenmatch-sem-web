package com.zago.screenmatch;

import com.zago.screenmatch.model.DadosSeries;
import com.zago.screenmatch.service.ConsumoAPI;
import com.zago.screenmatch.service.ConverteDados;
import com.zago.screenmatch.service.IConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var consumoAPI = new ConsumoAPI();
        var resultadoAPI = consumoAPI.obterDados("https://www.omdbapi.com/?t=game-of-thrones&apikey=bea79146");
        ConverteDados conversor = new ConverteDados();
        DadosSeries dadosSerie = conversor.obterDados(resultadoAPI, DadosSeries.class);

        System.out.println(dadosSerie);


    }
}
