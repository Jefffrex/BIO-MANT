package pe.edu.upn.biomant.entity.converter;

import org.junit.jupiter.api.Test;
import pe.edu.upn.biomant.entity.Prioridad;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PrioridadConverterTest {
    private final PrioridadConverter converter = new PrioridadConverter();

    @Test
    void writesValuesAcceptedByExistingMysqlCheckConstraint() {
        assertEquals("Baja", converter.convertToDatabaseColumn(Prioridad.BAJA));
        assertEquals("Media", converter.convertToDatabaseColumn(Prioridad.MEDIA));
        assertEquals("Alta", converter.convertToDatabaseColumn(Prioridad.ALTA));
        assertEquals("Crítica", converter.convertToDatabaseColumn(Prioridad.CRITICA));
    }

    @Test
    void readsLegacyLabelsAndEnumStyleValues() {
        assertEquals(Prioridad.BAJA, converter.convertToEntityAttribute("Baja"));
        assertEquals(Prioridad.MEDIA, converter.convertToEntityAttribute("Media"));
        assertEquals(Prioridad.ALTA, converter.convertToEntityAttribute("Alta"));
        assertEquals(Prioridad.CRITICA, converter.convertToEntityAttribute("Crítica"));
        assertEquals(Prioridad.CRITICA, converter.convertToEntityAttribute("CRITICA"));
    }
}
