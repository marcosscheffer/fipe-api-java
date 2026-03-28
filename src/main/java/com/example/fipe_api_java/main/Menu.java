package com.example.fipe_api_java.main;

import com.example.fipe_api_java.services.ConvertData;
import com.example.fipe_api_java.services.RequestApi;
import java.util.Scanner;
import java.util.Comparator;
import java.util.List;
import com.example.fipe_api_java.models.Data;
import java.util.Optional;
import com.example.fipe_api_java.models.Models;
import com.example.fipe_api_java.models.Vehicle;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Menu {
    final String URL_BASE = "https://parallelum.com.br/fipe/api/v1/";
    RequestApi requestApi = new RequestApi();
    ConvertData ConvertData = new ConvertData();

    public void showMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String url = URL_BASE;
            System.out.println("1 - Carros");
            System.out.println("2 - Motos");
            System.out.println("3 - Caminhões");
            System.out.println("4 - Sair");
            System.out.print("Escolha tipo do veículo: ");
            String type = scanner.nextLine();

            switch (type) {
                case "1":
                    url += "carros/marcas/";
                    break;
                case "2":
                    url += "motos/marcas/";
                    break;
                case "3":
                    url += "caminhoes/marcas/";
                    break;
                case "4":
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    continue;
            }

            String response = requestApi.request(url);
            List<Data> brands = ConvertData.convertList(response, Data.class);

            while (true) {
                System.out.println("Marcas disponíveis:");
                brands.stream().sorted(Comparator.comparing(b -> Integer.valueOf(b.id()))).toList()
                        .forEach(System.out::println);
                System.out.print("Digite o código da marca para ver os modelos: ");
                String brand = scanner.nextLine();
                Optional<Data> selectedBrand =
                        brands.stream().filter(b -> b.id().equals(brand)).findFirst();

                if (selectedBrand.isPresent()) {
                    url += brand + "/modelos/";
                    break;
                } else {
                    System.out.println("Marca não encontrada.");
                    continue;
                }
            }

            response = requestApi.request(url);
            Models models = ConvertData.convertData(response, Models.class);

            while (true) {
                System.out.println("Modelos disponíveis:");
                models.models().stream().sorted(Comparator.comparing(m -> Integer.valueOf(m.id())))
                        .toList().forEach(System.out::println);
                System.out.print("Digite o nome do modelo para ver os anos: ");
                String model = scanner.nextLine();
                List<Data> selectedModels = models.models().stream()
                        .filter(m -> m.name().toUpperCase().contains(model.toUpperCase())).toList();
                if (selectedModels.isEmpty()) {
                    System.out.println("Modelo não encontrado.");
                    continue;
                } else {
                    System.out.println("Modelos encontrados:");
                    selectedModels.forEach(System.out::println);

                    while (true) {
                        System.out.print("Digite o código do modelo para ver os anos: ");
                        String modelCode = scanner.nextLine();
                        Optional<Data> selectedModel = selectedModels.stream()
                                .filter(m -> m.id().equals(modelCode)).findFirst();
                        if (selectedModel.isPresent()) {
                            url += modelCode + "/anos/";
                            break;
                        } else {
                            System.out.println("Código do modelo não encontrado.");
                            continue;
                        }
                    }
                    break;
                }
            }
            response = requestApi.request(url);
            List<Data> vehicles = ConvertData.convertList(response, Data.class);
            System.out.println("Avaliação de carros disponíveis: ");
            for (Data vehicle : vehicles) {
                response = requestApi.request(url + vehicle.id());
                Vehicle vehicleData = ConvertData.convertData(response, Vehicle.class);
                System.out.println(vehicleData);
            }
        }
    }
}
