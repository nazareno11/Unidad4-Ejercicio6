package com.programacion4.unidad4ej6.feature.insumo.dtos.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class InsumoCreateDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 50, message = "El nombre debe tener entre 3 y 50 caracteres")
    private String nombre;

    @NotBlank(message = "El codigo es obligatorio")
    @Pattern(regexp = "^LUMI-\\d{4}$", message = "El código debe seguir el formato LUMI-XXXX (X numericos)")
    private String codigoInterno;

    @NotNull(message = "El precio inicial es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio inicial debe ser mayor a 0")
    private double precioInicial;

    public InsumoCreateDTO() {

    }

}
