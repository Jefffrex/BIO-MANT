export type EstadoEquipo = 'OPERATIVO' | 'EN_MANTENIMIENTO' | 'FUERA_DE_SERVICIO';
export interface Equipo {
 id:number; codigo:string; nombre:string; categoria:string; marca:string; modelo:string;
 ubicacion:string; estado:EstadoEquipo; fechaRegistro:string;
}
export interface EquipoRequest {
 codigo:string; nombre:string; categoria:string; marca:string; modelo:string;
 ubicacion:string; estado:EstadoEquipo;
}
