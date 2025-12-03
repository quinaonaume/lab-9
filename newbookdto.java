package com.echaluce.graphql_example.dto;

public record NewBookDto(
        String title,
        int pages,
        Long authId
) {
}
