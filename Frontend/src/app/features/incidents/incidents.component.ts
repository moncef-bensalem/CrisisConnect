import { Component, OnInit, inject } from '@angular/core';
import { JsonPipe } from '@angular/common';
import { ApiService } from '../../core/api.service';

/** Écran Signalements (MS1) — responsable : Sameh. Squelette S4, à compléter. */
@Component({
  selector: 'app-incidents',
  standalone: true,
  imports: [JsonPipe],
  template: `
    <h2>Signalements (MS1)</h2>
    <pre>{{ data | json }}</pre>
  `
})
export class IncidentListComponent implements OnInit {
  private api = inject(ApiService);
  data: unknown = [];

  ngOnInit(): void {
    this.api.get('incidents').subscribe(d => (this.data = d));
  }
}
