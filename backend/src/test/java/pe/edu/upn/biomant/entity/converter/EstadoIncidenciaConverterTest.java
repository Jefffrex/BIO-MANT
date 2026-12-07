package pe.edu.upn.biomant.entity.converter;

import org.junit.jupiter.api.Test;
import pe.edu.upn.biomant.entity.EstadoIncidencia;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EstadoIncidenciaConverterTest {
    private final EstadoIncidenciaConverter converter = new EstadoIncidenciaConverter();

    @Test
    void writesValuesAcceptedByExistingMysqlCheckConstraint() {
        assertEquals("Reportada", converter.convertToDatabaseColumn(EstadoIncidencia.REPORTADA));
        assertEquals("En atención", converter.convertToDatabaseColumn(EstadoIncidencia.EN_ATENCION));
        assertEquals("Resuelta", converter.convertToDatabaseColumn(EstadoIncidencia.RESUELTA));
    }

    @Test
    void readsLegacyLabelsAndEnumStyleValues() {
        assertEquals(EstadoIncidencia.REPORTADA, converter.convertToEntityAttribute("Reportada"));
        assertEquals(EstadoIncidencia.EN_ATENCION, converter.convertToEntityAttribute("En atención"));
        assertEquals(EstadoIncidencia.EN_ATENCION, converter.convertToEntityAttribute("EN_ATENCION"));
        assertEquals(EstadoIncidencia.RESUELTA, converter.convertToEntityAttribute("Resuelta"));
    }
}
