export type Prioridad = 'BAJA' | 'MEDIA' | 'ALTA' | 'CRITICA';
export type EstadoIncidencia = 'REPORTADA' | 'EN_ATENCION' | 'RESUELTA';
export interface Incidencia {
 id:number; equipoId:number; equipoCodigo:string; equipoNombre:string;
 fechaReporte:string; descripcion:string; prioridad:Prioridad; estado:EstadoIncidencia;
 reportadoPor:string; tecnicoAsignado?:string|null; diagnostico?:string|null;
 accionCorrectiva?:string|null; fechaResolucion?:string|null;
}
export interface IncidenciaRequest {
 equipoId:number; descripcion:string; prioridad:Prioridad; reportadoPor:string;
}
export interface SeguimientoRequest {
 estado:EstadoIncidencia; tecnicoAsignado?:string; diagnostico?:string; accionCorrectiva?:string;
}
