package com.xfiles.xfiles.models;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class fileModel {

    @NotNull(message = "El numero de folio no puede estar vacío")
    @Min(value = 1, message = "El nivel no puede ser menor a 1.")
    private int id;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String tag;

    @NotBlank(message = "El tipo no puede estar vacío")
    private String type;

    @NotNull(message = "El nivel de peligro no puede estar vacío")
    @Min(value = 1, message = "El nivel de peligro no puede ser menor a 1.")
    @Max(value = 10, message = "El nivel de peligro no puede ser mas de 10")
    private int dangerLevel;

    @NotNull(message = "No puede estar vacío")
    private boolean isConfirmed;

    @NotNull(message = "El costo no puede estar vacío")
    @Min(value = 1, message = "El costo no puede ser menor a 1.")
    private double cost;

    @NotBlank(message = "La fecha es obligatoria")
    private String sightingDate;
}
