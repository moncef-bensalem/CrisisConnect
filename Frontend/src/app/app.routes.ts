import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'dashboard', loadComponent: () => import('./features/dashboard/dashboard.component').then(m => m.DashboardComponent) },
  { path: 'incidents', loadComponent: () => import('./features/incidents/incidents.component').then(m => m.IncidentListComponent) },
  { path: 'volunteers', loadComponent: () => import('./features/volunteers/volunteers.component').then(m => m.VolunteerListComponent) },
  { path: 'missions', loadComponent: () => import('./features/missions/missions.component').then(m => m.MissionListComponent) },
  { path: 'resources', loadComponent: () => import('./features/resources/resources.component').then(m => m.ResourceListComponent) },
  { path: 'map', loadComponent: () => import('./features/map/map.component').then(m => m.MapViewComponent) },
];
