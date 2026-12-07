import { CommonModule } from '@angular/common';
import { HttpErrorResponse } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Equipo, EquipoRequest } from '../../models/equipo.model';
import { EquipoService } from '../../services/equipo.service';

@Component({selector:'app-equipos',standalone:true,imports:[CommonModule,FormsModule],templateUrl:'./equipos.component.html'})
export class EquiposComponent implements OnInit {
 equipos:Equipo[]=[]; busqueda=''; mostrarFormulario=false; mensaje=''; error='';
 formulario:EquipoRequest=this.vacio();
 constructor(private service:EquipoService){}
 ngOnInit():void{this.cargar();}
 vacio():EquipoRequest{return {codigo:'',nombre:'',categoria:'',marca:'',modelo:'',ubicacion:'',estado:'OPERATIVO'};}
 cargar():void{this.service.listar().subscribe({next:d=>this.equipos=d,error:e=>this.error=this.mensajeError(e)});}
 get filtrados():Equipo[]{const q=this.busqueda.toLowerCase().trim();return this.equipos.filter(e=>e.codigo.toLowerCase().includes(q)||e.nombre.toLowerCase().includes(q)||e.ubicacion.toLowerCase().includes(q));}
 guardar():void{
  this.error='';this.mensaje='';
  this.service.crear(this.formulario).subscribe({
   next:()=>{this.mensaje='Equipo registrado correctamente.';this.formulario=this.vacio();this.mostrarFormulario=false;this.cargar();},
   error:e=>this.error=this.mensajeError(e)
  });
 }
 mensajeError(e:HttpErrorResponse):string{return e.error?.message||'No se pudo completar la operación. Verifique los datos y el servidor.';}
}
