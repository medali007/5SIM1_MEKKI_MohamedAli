import { TestBed } from '@angular/core/testing';
import { of } from 'rxjs';
import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { Entreprise } from '../../models/entreprise.model';
import { Equipe } from '../../models/equipe.model';
import { EntrepriseService } from '../../services/entreprise.service';
import { EquipeService } from '../../services/equipe.service';
import { EquipesComponent } from './equipes';

describe('EquipesComponent', () => {
  const equipes: Equipe[] = [
    { id: 1, nom: 'Equipe A', specialite: 'DevOps', entreprise: { id: 4 } },
  ];
  const entreprises: Entreprise[] = [{ id: 4, nom: 'Acme', adresse: 'Tunis' }];
  const equipeService = {
    getAll: vi.fn(() => of(equipes)),
    add: vi.fn((equipe: Equipe) => of(equipe)),
    update: vi.fn((equipe: Equipe) => of(equipe)),
    delete: vi.fn(() => of(void 0)),
  };
  const entrepriseService = {
    getAll: vi.fn(() => of(entreprises)),
  };
  let component: EquipesComponent;

  beforeEach(() => {
    vi.clearAllMocks();
    TestBed.configureTestingModule({
      imports: [EquipesComponent],
      providers: [
        { provide: EquipeService, useValue: equipeService },
        { provide: EntrepriseService, useValue: entrepriseService },
      ],
    });
    component = TestBed.createComponent(EquipesComponent).componentInstance;
  });

  afterEach(() => vi.restoreAllMocks());

  it('loads equipes and entreprises on initialization', () => {
    component.ngOnInit();

    expect(equipeService.getAll).toHaveBeenCalledOnce();
    expect(entrepriseService.getAll).toHaveBeenCalledOnce();
    expect(component.equipes()).toEqual(equipes);
    expect(component.entreprises()).toEqual(entreprises);
  });

  it('opens a blank add form and updates equipe fields', () => {
    component.openAdd();
    component.update('nom', 'Equipe B');

    expect(component.current()).toEqual({ nom: 'Equipe B', specialite: '' });
    expect(component.selectedEntrepriseId()).toBeNull();
    expect(component.editMode()).toBe(false);
    expect(component.showForm()).toBe(true);

    component.cancel();
    expect(component.showForm()).toBe(false);
  });

  it('copies an equipe and its entreprise when entering edit mode', () => {
    const equipe = equipes[0];
    component.edit(equipe);
    component.update('specialite', 'Cloud');

    expect(component.current()).toEqual({ ...equipe, specialite: 'Cloud' });
    expect(component.selectedEntrepriseId()).toBe(4);
    expect(component.editMode()).toBe(true);
    expect(equipe.specialite).toBe('DevOps');

    component.edit({ nom: 'Sans entreprise', specialite: 'QA' });
    expect(component.selectedEntrepriseId()).toBeNull();
  });

  it('adds an equipe with its selected entreprise and reloads', () => {
    component.openAdd();
    component.update('nom', 'Equipe B');
    component.selectedEntrepriseId.set(4);
    component.save();

    expect(equipeService.add).toHaveBeenCalledWith({
      nom: 'Equipe B',
      specialite: '',
      entreprise: { id: 4 },
    });
    expect(equipeService.getAll).toHaveBeenCalledOnce();
    expect(component.showForm()).toBe(false);
  });

  it('updates an equipe without an entreprise when none is selected', () => {
    component.edit(equipes[0]);
    component.selectedEntrepriseId.set(null);
    component.save();

    expect(equipeService.update).toHaveBeenCalledWith({
      ...equipes[0],
      entreprise: undefined,
    });
    expect(equipeService.add).not.toHaveBeenCalled();
    expect(equipeService.getAll).toHaveBeenCalledOnce();
    expect(component.showForm()).toBe(false);
  });

  it('deletes only after confirmation and reloads after deletion', () => {
    const confirmSpy = vi.spyOn(globalThis, 'confirm');

    confirmSpy.mockReturnValue(false);
    component.delete(1);
    expect(equipeService.delete).not.toHaveBeenCalled();

    confirmSpy.mockReturnValue(true);
    component.delete(1);
    expect(equipeService.delete).toHaveBeenCalledWith(1);
    expect(equipeService.getAll).toHaveBeenCalledOnce();
  });
});
