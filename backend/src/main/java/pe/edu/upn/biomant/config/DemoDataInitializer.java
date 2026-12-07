package pe.edu.upn.biomant.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upn.biomant.entity.*;
import pe.edu.upn.biomant.repository.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Carga de demostración idempotente: completa equipos e incidencias faltantes
 * por separado. Puede ejecutarse más de una vez sin duplicar los datos demo.
 */
@Component
public class DemoDataInitializer implements CommandLineRunner {
    private final EquipoRepository equipos;
    private final IncidenciaRepository incidencias;

    public DemoDataInitializer(EquipoRepository equipos, IncidenciaRepository incidencias) {
        this.equipos = equipos;
        this.incidencias = incidencias;
    }

    @Override
    @Transactional
    public void run(String... args) {
        Map<String, EquipoBiomedico> equiposDemo = cargarEquiposFaltantes();
        cargarIncidenciasFaltantes(equiposDemo);
    }

    private Map<String, EquipoBiomedico> cargarEquiposFaltantes() {
        String[][] datos = {
            {"BIO-001","Monitor de signos vitales","Monitoreo","Mindray","UMEC10","UCI - Box 01"},
            {"BIO-002","Bomba de infusión","Infusión","B. Braun","Infusomat Space","Hospitalización - 201"},
            {"BIO-003","Electrocardiógrafo","Diagnóstico","Edan","SE-1200","Consultorio 02"},
            {"BIO-004","Aspirador de secreciones","Aspiración","Yuwell","7E-A","Emergencia"},
            {"BIO-005","Desfibrilador","Emergencia","Zoll","R Series","Tópico de emergencia"},
            {"BIO-006","Monitor multiparámetro","Monitoreo","Philips","Efficia CM100","UCI - Box 02"},
            {"BIO-007","Bomba de jeringa","Infusión","Fresenius","Agilia SP","UCI - Box 03"},
            {"BIO-008","Oxímetro de pulso","Monitoreo","Nonin","7500","Hospitalización - 202"},
            {"BIO-009","Nebulizador","Terapia respiratoria","Omron","NE-C28","Terapia respiratoria"},
            {"BIO-010","Cama clínica eléctrica","Hospitalario","Hillrom","Centuris","Hospitalización - 203"},
            {"BIO-011","Monitor fetal","Diagnóstico","Edan","F3","Obstetricia"},
            {"BIO-012","Electrobisturí","Quirófano","Bowa","ARC 100","Sala de operaciones 01"},
            {"BIO-013","Lámpara cialítica","Quirófano","Dräger","Polaris","Sala de operaciones 02"},
            {"BIO-014","Centrífuga de laboratorio","Laboratorio","Hettich","EBA 200","Laboratorio"},
            {"BIO-015","Microscopio óptico","Laboratorio","Olympus","CX23","Laboratorio"},
            {"BIO-016","Refrigeradora de vacunas","Cadena de frío","Meling","YC-315L","Farmacia"},
            {"BIO-017","Esterilizador autoclave","Esterilización","Tuttnauer","3870EA","Central de esterilización"},
            {"BIO-018","Ventilador mecánico","Soporte respiratorio","Dräger","Savina 300","UCI - Box 04"},
            {"BIO-019","Glucómetro","Diagnóstico","Accu-Chek","Guide","Triaje"},
            {"BIO-020","Balanza digital","Evaluación","Seca","769","Consultorio 01"}
        };

        Map<String, EquipoBiomedico> resultado = new LinkedHashMap<>();
        for (String[] dato : datos) {
            EquipoBiomedico equipo = equipos.findByCodigoIgnoreCase(dato[0]).orElseGet(() -> {
                EquipoBiomedico nuevo = new EquipoBiomedico();
                nuevo.setCodigo(dato[0]);
                nuevo.setNombre(dato[1]);
                nuevo.setCategoria(dato[2]);
                nuevo.setMarca(dato[3]);
                nuevo.setModelo(dato[4]);
                nuevo.setUbicacion(dato[5]);
                nuevo.setEstado(EstadoEquipo.OPERATIVO);
                return equipos.save(nuevo);
            });
            resultado.put(dato[0], equipo);
        }
        equipos.flush();
        return resultado;
    }

    private void cargarIncidenciasFaltantes(Map<String, EquipoBiomedico> equiposDemo) {
        String[] codigos = {"BIO-001","BIO-002","BIO-003","BIO-004","BIO-005","BIO-006","BIO-007","BIO-008","BIO-009","BIO-016"};
        String[] descripciones = {
            "El monitor presenta una alarma intermitente durante la prueba de encendido.",
            "La bomba de infusión muestra una alerta de oclusión sin obstrucción visible.",
            "El electrocardiógrafo no imprime el reporte de prueba.",
            "El aspirador presenta una disminución de succión durante la verificación.",
            "El desfibrilador requiere revisión de batería en la inspección programada.",
            "El monitor presenta lecturas inestables en el sensor de saturación.",
            "La bomba de jeringa presenta dificultad al reconocer la jeringa instalada.",
            "El oxímetro no mantiene la lectura al mover el sensor.",
            "El nebulizador presenta ruido anormal durante el funcionamiento.",
            "La refrigeradora registra una variación de temperatura en la prueba simulada."
        };
        Prioridad[] prioridades = {
            Prioridad.ALTA, Prioridad.MEDIA, Prioridad.MEDIA, Prioridad.ALTA, Prioridad.BAJA,
            Prioridad.ALTA, Prioridad.MEDIA, Prioridad.BAJA, Prioridad.MEDIA, Prioridad.ALTA
        };
        EstadoIncidencia[] estados = {
            EstadoIncidencia.REPORTADA, EstadoIncidencia.EN_ATENCION, EstadoIncidencia.RESUELTA,
            EstadoIncidencia.REPORTADA, EstadoIncidencia.RESUELTA, EstadoIncidencia.EN_ATENCION,
            EstadoIncidencia.REPORTADA, EstadoIncidencia.RESUELTA, EstadoIncidencia.REPORTADA,
            EstadoIncidencia.EN_ATENCION
        };

        Set<String> descripcionesExistentes = incidencias.findAll().stream()
                .map(Incidencia::getDescripcion)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        List<Incidencia> pendientes = new ArrayList<>();
        for (int n = 0; n < descripciones.length; n++) {
            if (descripcionesExistentes.contains(descripciones[n])) continue;

            EquipoBiomedico equipo = equiposDemo.get(codigos[n]);
            if (equipo == null) continue;

            Incidencia incidencia = new Incidencia();
            incidencia.setEquipo(equipo);
            incidencia.setDescripcion(descripciones[n]);
            incidencia.setPrioridad(prioridades[n]);
            incidencia.setEstado(estados[n]);
            incidencia.setReportadoPor("Usuario de prueba " + (n + 1));
            incidencia.setFechaReporte(LocalDateTime.now().minusDays(n + 1L));

            if (estados[n] != EstadoIncidencia.REPORTADA) {
                incidencia.setTecnicoAsignado("Técnico de demostración");
            }
            if (estados[n] == EstadoIncidencia.RESUELTA) {
                incidencia.setDiagnostico("Se identificó una condición de conexión en la prueba simulada.");
                incidencia.setAccionCorrectiva("Se realizó ajuste y verificación funcional de prueba.");
                incidencia.setFechaResolucion(LocalDateTime.now().minusDays(n));
            }
            pendientes.add(incidencia);
        }

        if (!pendientes.isEmpty()) {
            incidencias.saveAll(pendientes);
            incidencias.flush();
        }
    }
}
