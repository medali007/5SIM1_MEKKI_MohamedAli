import { TestBed } from '@angular/core/testing';
import { of } from 'rxjs';
import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { Entreprise } from '../../models/entreprise.model';
import { EntrepriseService } from '../../services/entreprise.service';
import { EntreprisesComponent } from './entreprises';

describe('EntreprisesComponent', () => {
  const entreprises: Entreprise[] = [{ id: 1, nom: 'Acme', adresse: 'Tunis' }];
  const service = {
    getAll: vi.fn(() => of(entreprises)),
    add: vi.fn((entreprise: Entreprise) => of(entreprise)),
    update: vi.fn((entreprise: Entreprise) => of(entreprise)),
    delete: vi.fn(() => of(void 0)),
  };
  let component: EntreprisesComponent;

  beforeEach(() => {
    vi.clearAllMocks();
    TestBed.configureTestingModule({
      imports: [EntreprisesComponent],
      providers: [{ provide: EntrepriseService, useValue: service }],
    });
    component = TestBed.createComponent(EntreprisesComponent).componentInstance;
  });

  afterEach(() => vi.restoreAllMocks());

  it('loads entreprises on initialization and updates the signal', () => {
    component.ngOnInit();

    expect(service.getAll).toHaveBeenCalledOnce();
    expect(component.entreprises()).toEqual(entreprises);
  });

  it('opens a blank add form, updates fields and cancels it', () => {
    component.openAdd();
    component.update('nom', 'NewCo');

    expect(component.current()).toEqual({ nom: 'NewCo', adresse: '' });
    expect(component.editMode()).toBe(false);
    expect(component.showForm()).toBe(true);

    component.cancel();
    expect(component.showForm()).toBe(false);
  });

  it('copies an entreprise when entering edit mode', () => {
    const entreprise = entreprises[0];
    component.edit(entreprise);
    component.update('adresse', 'Sousse');

    expect(component.current()).toEqual({ ...entreprise, adresse: 'Sousse' });
    expect(entreprise.adresse).toBe('Tunis');
    expect(component.editMode()).toBe(true);
    expect(component.showForm()).toBe(true);
  });

  it('adds an entreprise, reloads the list and closes the form', () => {
    component.openAdd();
    component.update('nom', 'NewCo');
    component.save();

    expect(service.add).toHaveBeenCalledWith({ nom: 'NewCo', adresse: '' });
    expect(service.update).not.toHaveBeenCalled();
    expect(service.getAll).toHaveBeenCalledOnce();
    expect(component.entreprises()).toEqual(entreprises);
    expect(component.showForm()).toBe(false);
  });

  it('updates an entreprise, reloads the list and closes the form', () => {
    component.edit(entreprises[0]);
    component.update('adresse', 'Sousse');
    component.save();

    expect(service.update).toHaveBeenCalledWith({
      ...entreprises[0],
      adresse: 'Sousse',
    });
    expect(service.add).not.toHaveBeenCalled();
    expect(service.getAll).toHaveBeenCalledOnce();
    expect(component.showForm()).toBe(false);
  });

  it('deletes only after confirmation and reloads after deletion', () => {
    const confirmSpy = vi.spyOn(globalThis, 'confirm');

    confirmSpy.mockReturnValue(false);
    component.delete(1);
    expect(service.delete).not.toHaveBeenCalled();

    confirmSpy.mockReturnValue(true);
    component.delete(1);
    expect(service.delete).toHaveBeenCalledWith(1);
    expect(service.getAll).toHaveBeenCalledOnce();
  });
});
