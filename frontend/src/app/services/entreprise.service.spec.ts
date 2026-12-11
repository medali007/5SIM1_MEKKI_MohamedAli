import { provideHttpClient } from '@angular/common/http';
import {
  HttpTestingController,
  provideHttpClientTesting,
} from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { Entreprise } from '../models/entreprise.model';
import { EntrepriseService } from './entreprise.service';

describe('EntrepriseService', () => {
  let service: EntrepriseService;
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    service = TestBed.inject(EntrepriseService);
    http = TestBed.inject(HttpTestingController);
  });

  afterEach(() => http.verify());

  it('gets all entreprises', () => {
    service.getAll().subscribe();
    const request = http.expectOne('http://localhost:8080/entreprise/all');
    expect(request.request.method).toBe('GET');
    request.flush([]);
  });

  it('gets an entreprise by id', () => {
    service.getById(7).subscribe();
    const request = http.expectOne('http://localhost:8080/entreprise/get/7');
    expect(request.request.method).toBe('GET');
    request.flush({ id: 7, nom: 'Acme', adresse: 'Tunis' });
  });

  it('creates an entreprise', () => {
    const entreprise: Entreprise = { nom: 'Acme', adresse: 'Tunis' };
    service.add(entreprise).subscribe();
    const request = http.expectOne('http://localhost:8080/entreprise/add');
    expect(request.request.method).toBe('POST');
    expect(request.request.body).toEqual(entreprise);
    request.flush({ id: 7, ...entreprise });
  });

  it('updates an entreprise', () => {
    const entreprise: Entreprise = { id: 7, nom: 'Acme', adresse: 'Tunis' };
    service.update(entreprise).subscribe();
    const request = http.expectOne('http://localhost:8080/entreprise/update');
    expect(request.request.method).toBe('PUT');
    expect(request.request.body).toEqual(entreprise);
    request.flush(entreprise);
  });

  it('deletes an entreprise', () => {
    service.delete(7).subscribe();
    const request = http.expectOne('http://localhost:8080/entreprise/delete/7');
    expect(request.request.method).toBe('DELETE');
    request.flush(null);
  });
});
