import { Component, OnInit, inject } from '@angular/core';
import { JsonPipe } from '@angular/common';
import { ApiService } from '../../core/api.service';

/** Écran Missions (MS3) — responsable : Anas. Squelette S4, à compléter. */
@Component({
  selector: 'app-missions',
  standalone: true,
  imports: [JsonPipe],
  template: `
    <h2>Missions (MS3)</h2>
    <pre>{{ data | json }}</pre>
  `
})
export class MissionListComponent implements OnInit {
  private api = inject(ApiService);
  data: unknown = [];

  ngOnInit(): void {
    this.api.get('missions').subscribe(d => (this.data = d));
  }
}
