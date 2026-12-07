import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { forkJoin } from 'rxjs';
import { Equipo } from '../../models/equipo.model';
import { Incidencia } from '../../models/incidencia.model';
import { EquipoService } from '../../services/equipo.service';
import { IncidenciaService } from '../../services/incidencia.service';
@Component({selector:'app-dashboard',standalone:true,imports:[CommonModule,RouterLink],templateUrl:'./dashboard.component.html'})
export class DashboardComponent implements OnInit {
 equipos:Equipo[]=[]; incidencias:Incidencia[]=[]; error=''; cargando=true;
 constructor(private equipoService:EquipoService,private incidenciaService:IncidenciaService){}
 ngOnInit():void{
  forkJoin({equipos:this.equipoService.listar(),incidencias:this.incidenciaService.listar()}).subscribe({
   next:d=>{this.equipos=d.equipos;this.incidencias=d.incidencias;this.cargando=false;},
   error:()=>{this.error='No se pudo conectar con el servidor. Verifique que Spring Boot esté ejecutándose.';this.cargando=false;}
  });
 }
 get reportadas():number{return this.incidencias.filter(i=>i.estado==='REPORTADA').length;}
 get enAtencion():number{return this.incidencias.filter(i=>i.estado==='EN_ATENCION').length;}
 get resueltas():number{return this.incidencias.filter(i=>i.estado==='RESUELTA').length;}
 etiqueta(estado:string):string{return estado.replaceAll('_',' ');}
}
