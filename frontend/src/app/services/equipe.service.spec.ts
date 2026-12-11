import { provideHttpClient } from '@angular/common/http';
import {
  HttpTestingController,
  provideHttpClientTesting,
} from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { Equipe } from '../models/equipe.model';
import { EquipeService } from './equipe.service';

describe('EquipeService', () => {
  let service: EquipeService;
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    service = TestBed.inject(EquipeService);
    http = TestBed.inject(HttpTestingController);
  });

  afterEach(() => http.verify());

  it('gets all equipes', () => {
    service.getAll().subscribe();
    const request = http.expectOne('http://localhost:8080/equipe/all');
    expect(request.request.method).toBe('GET');
    request.flush([]);
  });

  it('gets an equipe by id', () => {
    service.getById(7).subscribe();
    const request = http.expectOne('http://localhost:8080/equipe/get/7');
    expect(request.request.method).toBe('GET');
    request.flush({ id: 7, nom: 'Equipe A', specialite: 'DevOps' });
  });

  it('creates an equipe', () => {
    const equipe: Equipe = { nom: 'Equipe A', specialite: 'DevOps' };
    service.add(equipe).subscribe();
    const request = http.expectOne('http://localhost:8080/equipe/add');
    expect(request.request.method).toBe('POST');
    expect(request.request.body).toEqual(equipe);
    request.flush({ id: 7, ...equipe });
  });

  it('updates an equipe', () => {
    const equipe: Equipe = { id: 7, nom: 'Equipe A', specialite: 'DevOps' };
    service.update(equipe).subscribe();
    const request = http.expectOne('http://localhost:8080/equipe/update');
    expect(request.request.method).toBe('PUT');
    expect(request.request.body).toEqual(equipe);
    request.flush(equipe);
  });

  it('deletes an equipe', () => {
    service.delete(7).subscribe();
    const request = http.expectOne('http://localhost:8080/equipe/delete/7');
    expect(request.request.method).toBe('DELETE');
    request.flush(null);
  });

  it('assigns an equipe to an entreprise', () => {
    service.assignToEntreprise(7, 3).subscribe();
    const request = http.expectOne(
      'http://localhost:8080/equipe/assign-entreprise/7/3',
    );
    expect(request.request.method).toBe('PUT');
    expect(request.request.body).toEqual({});
    request.flush({ id: 7, nom: 'Equipe A', specialite: 'DevOps' });
  });
});
