package br.com.rafael;

import br.com.rafael.exception.ErroFormatoCep;
import br.com.rafael.model.Endereco;
import br.com.rafael.service.RequisicaoApi;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.Scanner;

public class Main {
    static void main() {
        System.out.println("Digite seu CEP e o programa devolverá seu endereço:");
        System.out.println("Digite sair para encerrar o programa.");
        String cep = "";


        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                cep = input.nextLine().trim().replace("-", "");

                if (cep.equalsIgnoreCase("sair")) {
                    System.out.println("Encerrando o programa. Até logo!");
                    break;
                }

                try {
                    if (!cep.matches("\\d{8}")) {
                        throw new ErroFormatoCep("Formato de CEP inválido! Tente novamente.");
                    }

                    System.out.println("Conectando a API...");
                    RequisicaoApi requisicao = new RequisicaoApi();
                    String jsonBruto = requisicao.buscarCep(cep);

                    Gson gson = new GsonBuilder().setPrettyPrinting().create();
                    Endereco meuEndereco = gson.fromJson(jsonBruto, Endereco.class);

                    if (!meuEndereco.erro()) {
                        System.out.println(meuEndereco);
                        System.out.println();
                        System.out.println("Digite outro CEP ou 'sair' para encerrar o programa.");
                    } else {
                        System.out.println("O CEP digitado não existe!");
                    }

                } catch (ErroFormatoCep e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }
}