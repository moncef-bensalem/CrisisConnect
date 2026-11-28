import { Component, OnInit, inject } from '@angular/core';
import { JsonPipe } from '@angular/common';
import { ApiService } from '../../core/api.service';

/** Écran Bénévoles (MS2) — responsable : Arij. Squelette S4, à compléter. */
@Component({
  selector: 'app-volunteers',
  standalone: true,
  imports: [JsonPipe],
  template: `
    <h2>Bénévoles (MS2)</h2>
    <pre>{{ data | json }}</pre>
  `
})
export class VolunteerListComponent implements OnInit {
  private api = inject(ApiService);
  data: unknown = [];

  ngOnInit(): void {
    this.api.get('volunteers').subscribe(d => (this.data = d));
  }
}
