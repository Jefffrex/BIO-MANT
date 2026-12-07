import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Incidencia, IncidenciaRequest, SeguimientoRequest } from '../models/incidencia.model';
@Injectable({providedIn:'root'})
export class IncidenciaService {
 private readonly url='http://localhost:8080/api/incidencias';
 constructor(private http:HttpClient){}
 listar(estado?:string,prioridad?:string):Observable<Incidencia[]>{
  let params=new HttpParams(); if(estado)params=params.set('estado',estado); if(prioridad)params=params.set('prioridad',prioridad);
  return this.http.get<Incidencia[]>(this.url,{params});
 }
 crear(datos:IncidenciaRequest):Observable<Incidencia>{return this.http.post<Incidencia>(this.url,datos);}
 actualizarSeguimiento(id:number,datos:SeguimientoRequest):Observable<Incidencia>{return this.http.patch<Incidencia>(`${this.url}/${id}/seguimiento`,datos);}
 historialEquipo(id:number):Observable<Incidencia[]>{return this.http.get<Incidencia[]>(`http://localhost:8080/api/equipos/${id}/incidencias`);}
}
