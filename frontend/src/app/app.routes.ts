import { Routes } from '@angular/router';
import { DashboardComponent } from './components/dashboard/dashboard.component';
import { EquiposComponent } from './components/equipos/equipos.component';
import { IncidenciasComponent } from './components/incidencias/incidencias.component';
export const routes: Routes = [
 {path:'',component:DashboardComponent},
 {path:'equipos',component:EquiposComponent},
 {path:'incidencias',component:IncidenciasComponent},
 {path:'**',redirectTo:''}
];
