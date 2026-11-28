import { Component, OnInit, inject } from '@angular/core';
import { DatePipe } from '@angular/common';
import { ApiService } from '../../core/api.service';

interface Stats {
  openIncidents?: number; availableVolunteers?: number; activeMissions?: number;
  lowStockResources?: number; notificationsSent?: number;
}
interface CrisisEvent { type: string; source: string; receivedAt: string; }

/**
 * Écran commun /dashboard (MS6, service Node.js).
 * Chaque membre complète la carte de son microservice.
 */
@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [DatePipe],
  template: `
    <h2>Tableau de bord de crise (MS6 · commun)</h2>
    <section class="cards">
      <div class="card"><b>{{ stats.openIncidents ?? 0 }}</b><span>Incidents ouverts · MS1</span></div>
      <div class="card"><b>{{ stats.availableVolunteers ?? 0 }}</b><span>Bénévoles disponibles · MS2</span></div>
      <div class="card"><b>{{ stats.activeMissions ?? 0 }}</b><span>Missions actives · MS3</span></div>
      <div class="card"><b>{{ stats.lowStockResources ?? 0 }}</b><span>Ressources en rupture · MS4</span></div>
      <div class="card"><b>{{ stats.notificationsSent ?? 0 }}</b><span>Notifications · MS5</span></div>
    </section>
    <h3>Fil d'activité</h3>
    <ul>
      @for (e of events; track $index) {
        <li>{{ e.receivedAt | date:'HH:mm:ss' }} — <code>{{ e.type }}</code> ({{ e.source }})</li>
      }
    </ul>
  `,
  styles: [`
    .cards { display:grid; grid-template-columns:repeat(5,1fr); gap:1rem; }
    .card { background:#fff; border-radius:8px; padding:1rem; box-shadow:0 1px 3px #0002; }
    .card b { display:block; font-size:2rem; color:var(--navy); }
    .card span { font-size:.85rem; }
  `]
})
export class DashboardComponent implements OnInit {
  private api = inject(ApiService);
  stats: Stats = {};
  events: CrisisEvent[] = [];

  ngOnInit(): void {
    this.api.get<Stats>('dashboard/stats').subscribe(s => (this.stats = s));
    this.api.get<CrisisEvent[]>('dashboard/events?limit=20').subscribe(e => (this.events = e));
  }
}
