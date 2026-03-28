package com.example.fipe_api_java.models;

import com.fasterxml.jackson.annotation.JsonAlias;

public record Data(@JsonAlias("nome") String name, @JsonAlias("codigo") String id) {

}
