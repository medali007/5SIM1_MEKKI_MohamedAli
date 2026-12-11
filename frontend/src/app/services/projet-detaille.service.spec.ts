import { provideHttpClient } from '@angular/common/http';
import {
  HttpTestingController,
  provideHttpClientTesting,
} from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { ProjetDetaille } from '../models/projet-detaille.model';
import { ProjetDetailleService } from './projet-detaille.service';

describe('ProjetDetailleService', () => {
  let service: ProjetDetailleService;
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    service = TestBed.inject(ProjetDetailleService);
    http = TestBed.inject(HttpTestingController);
  });

  afterEach(() => http.verify());

  it('gets all projets detailles', () => {
    service.getAll().subscribe();
    const request = http.expectOne('http://localhost:8080/projet-detaille/all');
    expect(request.request.method).toBe('GET');
    request.flush([]);
  });

  it('gets a projet detaille by id', () => {
    service.getById(7).subscribe();
    const request = http.expectOne(
      'http://localhost:8080/projet-detaille/get/7',
    );
    expect(request.request.method).toBe('GET');
    request.flush({
      id: 7,
      description: 'Plateforme de livraison',
      technologie: 'Java',
      coutProvisoire: 12000,
      dateDebut: '2026-01-01',
    });
  });

  it('creates a projet detaille', () => {
    const projet: ProjetDetaille = {
      description: 'Plateforme de livraison',
      technologie: 'Java',
      coutProvisoire: 12000,
      dateDebut: '2026-01-01',
    };
    service.add(projet).subscribe();
    const request = http.expectOne('http://localhost:8080/projet-detaille/add');
    expect(request.request.method).toBe('POST');
    expect(request.request.body).toEqual(projet);
    request.flush({ id: 7, ...projet });
  });

  it('updates a projet detaille', () => {
    const projet: ProjetDetaille = {
      id: 7,
      description: 'Plateforme de livraison',
      technologie: 'Java',
      coutProvisoire: 12000,
      dateDebut: '2026-01-01',
    };
    service.update(projet).subscribe();
    const request = http.expectOne(
      'http://localhost:8080/projet-detaille/update',
    );
    expect(request.request.method).toBe('PUT');
    expect(request.request.body).toEqual(projet);
    request.flush(projet);
  });

  it('deletes a projet detaille', () => {
    service.delete(7).subscribe();
    const request = http.expectOne(
      'http://localhost:8080/projet-detaille/delete/7',
    );
    expect(request.request.method).toBe('DELETE');
    request.flush(null);
  });

  it('assigns a projet to a projet detaille', () => {
    service.assignToProjet(7, 3).subscribe();
    const request = http.expectOne(
      'http://localhost:8080/projet-detaille/assign-projet/7/3',
    );
    expect(request.request.method).toBe('PUT');
    expect(request.request.body).toEqual({});
    request.flush({
      id: 7,
      description: 'Plateforme de livraison',
      technologie: 'Java',
      coutProvisoire: 12000,
      dateDebut: '2026-01-01',
    });
  });
});
