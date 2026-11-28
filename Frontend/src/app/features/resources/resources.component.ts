import { Component, OnInit, inject } from '@angular/core';
import { JsonPipe } from '@angular/common';
import { ApiService } from '../../core/api.service';

/** Écran Ressources (MS4) — responsable : Moncef. Squelette S4, à compléter. */
@Component({
  selector: 'app-resources',
  standalone: true,
  imports: [JsonPipe],
  template: `
    <h2>Ressources (MS4)</h2>
    <pre>{{ data | json }}</pre>
  `
})
export class ResourceListComponent implements OnInit {
  private api = inject(ApiService);
  data: unknown = [];

  ngOnInit(): void {
    this.api.get('resources').subscribe(d => (this.data = d));
  }
}
