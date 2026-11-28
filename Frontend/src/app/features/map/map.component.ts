import { Component, OnInit, inject } from '@angular/core';
import { JsonPipe } from '@angular/common';
import { ApiService } from '../../core/api.service';

/** Écran Carte des bénévoles (MS5) — responsable : Youssef. Squelette S4, à compléter. */
@Component({
  selector: 'app-map',
  standalone: true,
  imports: [JsonPipe],
  template: `
    <h2>Carte des bénévoles (MS5)</h2>
    <pre>{{ data | json }}</pre>
  `
})
export class MapViewComponent implements OnInit {
  private api = inject(ApiService);
  data: unknown = [];

  ngOnInit(): void {
    this.api.get('locations/nearby?lat=36.8&lng=10.18&radiusKm=10').subscribe(d => (this.data = d));
  }
}
