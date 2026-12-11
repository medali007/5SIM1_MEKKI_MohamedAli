import { provideHttpClient } from '@angular/common/http';
import {
  HttpTestingController,
  provideHttpClientTesting,
} from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { Projet } from '../models/projet.model';
import { ProjetService } from './projet.service';

describe('ProjetService', () => {
  let service: ProjetService;
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    service = TestBed.inject(ProjetService);
    http = TestBed.inject(HttpTestingController);
  });

  afterEach(() => http.verify());

  it('gets all projets', () => {
    service.getAll().subscribe();
    const request = http.expectOne('http://localhost:8080/projet/all');
    expect(request.request.method).toBe('GET');
    request.flush([]);
  });

  it('gets a projet by id', () => {
    service.getById(7).subscribe();
    const request = http.expectOne('http://localhost:8080/projet/get/7');
    expect(request.request.method).toBe('GET');
    request.flush({ id: 7, sujet: 'Migration cloud' });
  });

  it('creates a projet', () => {
    const projet: Projet = { sujet: 'Migration cloud' };
    service.add(projet).subscribe();
    const request = http.expectOne('http://localhost:8080/projet/add');
    expect(request.request.method).toBe('POST');
    expect(request.request.body).toEqual(projet);
    request.flush({ id: 7, ...projet });
  });

  it('updates a projet', () => {
    const projet: Projet = { id: 7, sujet: 'Migration cloud' };
    service.update(projet).subscribe();
    const request = http.expectOne('http://localhost:8080/projet/update');
    expect(request.request.method).toBe('PUT');
    expect(request.request.body).toEqual(projet);
    request.flush(projet);
  });

  it('deletes a projet', () => {
    service.delete(7).subscribe();
    const request = http.expectOne('http://localhost:8080/projet/delete/7');
    expect(request.request.method).toBe('DELETE');
    request.flush(null);
  });
});
