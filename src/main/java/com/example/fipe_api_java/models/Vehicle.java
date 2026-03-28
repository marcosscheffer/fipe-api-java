package com.example.fipe_api_java.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Vehicle(@JsonAlias("Marca") String brand, @JsonAlias("Modelo") String model,
                @JsonAlias("Valor") String value, @JsonAlias("AnoModelo") String year) {
}
