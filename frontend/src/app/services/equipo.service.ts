import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Equipo, EquipoRequest } from '../models/equipo.model';
@Injectable({providedIn:'root'})
export class EquipoService {
 private readonly url='http://localhost:8080/api/equipos';
 constructor(private http:HttpClient){}
 listar():Observable<Equipo[]>{return this.http.get<Equipo[]>(this.url);}
 crear(datos:EquipoRequest):Observable<Equipo>{return this.http.post<Equipo>(this.url,datos);}
 actualizar(id:number,datos:EquipoRequest):Observable<Equipo>{return this.http.put<Equipo>(`${this.url}/${id}`,datos);}
}
