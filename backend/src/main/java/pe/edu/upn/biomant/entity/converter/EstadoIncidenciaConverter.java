package pe.edu.upn.biomant.entity.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import pe.edu.upn.biomant.entity.EstadoIncidencia;

import java.text.Normalizer;
import java.util.Locale;

/**
 * Mantiene los enums de Java en la API (REPORTADA, EN_ATENCION, RESUELTA),
 * pero persiste las etiquetas compatibles con los CHECK existentes en MySQL:
 * Reportada, En atención y Resuelta.
 */
@Converter(autoApply = false)
public class EstadoIncidenciaConverter implements AttributeConverter<EstadoIncidencia, String> {

    @Override
    public String convertToDatabaseColumn(EstadoIncidencia estado) {
        if (estado == null) return null;
        return switch (estado) {
            case REPORTADA -> "Reportada";
            case EN_ATENCION -> "En atención";
            case RESUELTA -> "Resuelta";
        };
    }

    @Override
    public EstadoIncidencia convertToEntityAttribute(String valor) {
        if (valor == null || valor.isBlank()) return null;
        return switch (normalizar(valor)) {
            case "REPORTADA" -> EstadoIncidencia.REPORTADA;
            case "EN_ATENCION" -> EstadoIncidencia.EN_ATENCION;
            case "RESUELTA" -> EstadoIncidencia.RESUELTA;
            default -> throw new IllegalArgumentException("Estado de incidencia no reconocido en MySQL: " + valor);
        };
    }

    private String normalizar(String valor) {
        String sinAcentos = Normalizer.normalize(valor.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        return sinAcentos.toUpperCase(Locale.ROOT).replaceAll("[\\s-]+", "_");
    }
}
