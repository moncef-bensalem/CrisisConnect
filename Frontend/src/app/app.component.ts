import { Component } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink],
  template: `
    <nav class="nav">
      <strong>Crisis<span>Connect</span></strong>
      <a routerLink="/dashboard">Tableau de bord</a>
      <a routerLink="/incidents">Signalements</a>
      <a routerLink="/volunteers">Bénévoles</a>
      <a routerLink="/missions">Missions</a>
      <a routerLink="/resources">Ressources</a>
      <a routerLink="/map">Carte</a>
    </nav>
    <main><router-outlet /></main>
  `,
  styles: [`
    .nav { display:flex; gap:1.5rem; align-items:center; padding:1rem 2rem; background:var(--navy); color:#fff; }
    .nav span { color: var(--teal); }
    .nav a { color:#fff; text-decoration:none; }
    main { padding: 2rem; }
  `]
})
export class AppComponent {}
