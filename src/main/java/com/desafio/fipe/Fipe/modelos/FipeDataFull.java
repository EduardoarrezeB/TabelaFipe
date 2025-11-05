package com.desafio.fipe.Fipe.modelos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record FipeDataFull(
        @JsonProperty("vehicleType")
        int vehicleType,
        @JsonProperty("price")
        String price,
        @JsonProperty("brand")
        String brand,
        @JsonProperty("model")
        String model,
        @JsonProperty("modelYear")
        int year,
        @JsonProperty("fuel")
        String fuelType,
        @JsonProperty("codeFipe")
        String fipeCode,
        @JsonProperty("referenceMonth")
        String referenceMonth,
        @JsonProperty("fuelAcronym")
        char fuelAcronym
        ) {

}
