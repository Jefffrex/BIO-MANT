package pe.edu.upn.biomant.entity.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import pe.edu.upn.biomant.entity.Prioridad;

import java.text.Normalizer;
import java.util.Locale;

/**
 * Conserva los valores de enum en Java y la API, y escribe en MySQL las
 * etiquetas admitidas por chk_incidencia_prioridad.
 */
@Converter(autoApply = false)
public class PrioridadConverter implements AttributeConverter<Prioridad, String> {

    @Override
    public String convertToDatabaseColumn(Prioridad prioridad) {
        if (prioridad == null) return null;
        return switch (prioridad) {
            case BAJA -> "Baja";
            case MEDIA -> "Media";
            case ALTA -> "Alta";
            case CRITICA -> "Crítica";
        };
    }

    @Override
    public Prioridad convertToEntityAttribute(String valor) {
        if (valor == null || valor.isBlank()) return null;
        String normalizado = Normalizer.normalize(valor.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toUpperCase(Locale.ROOT);
        return switch (normalizado) {
            case "BAJA" -> Prioridad.BAJA;
            case "MEDIA" -> Prioridad.MEDIA;
            case "ALTA" -> Prioridad.ALTA;
            case "CRITICA" -> Prioridad.CRITICA;
            default -> throw new IllegalArgumentException("Prioridad no reconocida en MySQL: " + valor);
        };
    }
}
