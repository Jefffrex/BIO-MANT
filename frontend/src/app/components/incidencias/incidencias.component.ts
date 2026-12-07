import { CommonModule } from '@angular/common';
import { HttpErrorResponse } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Equipo } from '../../models/equipo.model';
import { Incidencia, IncidenciaRequest } from '../../models/incidencia.model';
import { EquipoService } from '../../services/equipo.service';
import { IncidenciaService } from '../../services/incidencia.service';

@Component({selector:'app-incidencias',standalone:true,imports:[CommonModule,FormsModule],templateUrl:'./incidencias.component.html'})
export class IncidenciasComponent implements OnInit {
 equipos:Equipo[]=[]; incidencias:Incidencia[]=[]; filtroEstado=''; filtroPrioridad='';
 mensaje=''; error=''; formulario:IncidenciaRequest=this.vacio();
 constructor(private equipoService:EquipoService,private incidenciaService:IncidenciaService){}
 ngOnInit():void{
  this.equipoService.listar().subscribe({next:d=>this.equipos=d,error:e=>this.error=this.mensajeError(e)});
  this.cargar();
 }
 vacio():IncidenciaRequest{return {equipoId:0,descripcion:'',prioridad:'MEDIA',reportadoPor:''};}
 cargar():void{this.incidenciaService.listar(this.filtroEstado,this.filtroPrioridad).subscribe({next:d=>this.incidencias=d,error:e=>this.error=this.mensajeError(e)});}
 guardar():void{
  this.error='';this.mensaje='';
  this.incidenciaService.crear(this.formulario).subscribe({
   next:()=>{this.mensaje='Incidencia registrada correctamente.';this.formulario=this.vacio();this.cargar();},
   error:e=>this.error=this.mensajeError(e)
  });
 }
 iniciar(i:Incidencia):void{
  this.error='';this.mensaje='';
  this.incidenciaService.actualizarSeguimiento(i.id,{estado:'EN_ATENCION',tecnicoAsignado:i.tecnicoAsignado||'Técnico de demostración'}).subscribe({
   next:()=>{this.mensaje='La incidencia pasó a En atención.';this.cargar();},error:e=>this.error=this.mensajeError(e)
  });
 }
 resolver(i:Incidencia):void{
  this.error='';this.mensaje='';
  if(!i.diagnostico?.trim()||!i.accionCorrectiva?.trim()){this.error='Para resolver debe completar el diagnóstico y la acción correctiva.';return;}
  this.incidenciaService.actualizarSeguimiento(i.id,{
   estado:'RESUELTA',tecnicoAsignado:i.tecnicoAsignado||'Técnico de demostración',
   diagnostico:i.diagnostico,accionCorrectiva:i.accionCorrectiva
  }).subscribe({next:()=>{this.mensaje='Incidencia resuelta y guardada en el historial.';this.cargar();},error:e=>this.error=this.mensajeError(e)});
 }
 etiqueta(v:string):string{return v.replaceAll('_',' ');}
 mensajeError(e:HttpErrorResponse):string{return e.error?.message||'No se pudo completar la operación. Verifique los datos y el servidor.';}
}
