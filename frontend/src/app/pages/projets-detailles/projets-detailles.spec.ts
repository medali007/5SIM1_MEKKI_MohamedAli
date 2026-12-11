import { TestBed } from '@angular/core/testing';
import { of } from 'rxjs';
import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { ProjetDetaille } from '../../models/projet-detaille.model';
import { Projet } from '../../models/projet.model';
import { ProjetDetailleService } from '../../services/projet-detaille.service';
import { ProjetService } from '../../services/projet.service';
import { ProjetsDetaillesComponent } from './projets-detailles';

describe('ProjetsDetaillesComponent', () => {
  const projetsDetailles: ProjetDetaille[] = [
    {
      id: 1,
      description: 'Plateforme de livraison',
      technologie: 'Java',
      coutProvisoire: 12000,
      dateDebut: '2026-01-01',
      projet: { id: 3 },
    },
  ];
  const projets: Projet[] = [{ id: 3, sujet: 'Livraison' }];
  const detailleService = {
    getAll: vi.fn(() => of(projetsDetailles)),
    add: vi.fn((projet: ProjetDetaille) => of(projet)),
    update: vi.fn((projet: ProjetDetaille) => of(projet)),
    delete: vi.fn(() => of(void 0)),
  };
  const projetService = {
    getAll: vi.fn(() => of(projets)),
  };
  let component: ProjetsDetaillesComponent;

  beforeEach(() => {
    vi.clearAllMocks();
    TestBed.configureTestingModule({
      imports: [ProjetsDetaillesComponent],
      providers: [
        { provide: ProjetDetailleService, useValue: detailleService },
        { provide: ProjetService, useValue: projetService },
      ],
    });
    component = TestBed.createComponent(ProjetsDetaillesComponent).componentInstance;
  });

  afterEach(() => vi.restoreAllMocks());

  it('loads detailed projects and projects on initialization', () => {
    component.ngOnInit();

    expect(detailleService.getAll).toHaveBeenCalledOnce();
    expect(projetService.getAll).toHaveBeenCalledOnce();
    expect(component.projetsDetailles()).toEqual(projetsDetailles);
    expect(component.projets()).toEqual(projets);
  });

  it('opens a blank add form, updates fields and cancels it', () => {
    component.openAdd();
    component.update('coutProvisoire', 15000);

    expect(component.current()).toEqual({
      description: '',
      technologie: '',
      coutProvisoire: 15000,
      dateDebut: '',
    });
    expect(component.selectedProjetId()).toBeNull();
    expect(component.editMode()).toBe(false);
    expect(component.showForm()).toBe(true);

    component.cancel();
    expect(component.showForm()).toBe(false);
  });

  it('copies a detailed project and its project association when editing', () => {
    component.edit(projetsDetailles[0]);
    component.update('technologie', 'Kotlin');

    expect(component.current()).toEqual({
      ...projetsDetailles[0],
      technologie: 'Kotlin',
    });
    expect(component.selectedProjetId()).toBe(3);
    expect(component.editMode()).toBe(true);
    expect(projetsDetailles[0].technologie).toBe('Java');

    component.edit({
      description: 'Standalone',
      technologie: 'Go',
      coutProvisoire: 100,
      dateDebut: '2026-02-01',
    });
    expect(component.selectedProjetId()).toBeNull();
  });

  it('adds a detailed project with its selected project and reloads', () => {
    component.openAdd();
    component.update('description', 'New detail');
    component.selectedProjetId.set(3);
    component.save();

    expect(detailleService.add).toHaveBeenCalledWith({
      description: 'New detail',
      technologie: '',
      coutProvisoire: 0,
      dateDebut: '',
      projet: { id: 3 },
    });
    expect(detailleService.getAll).toHaveBeenCalledOnce();
    expect(component.showForm()).toBe(false);
  });

  it('updates a detailed project without an association when none is selected', () => {
    component.edit(projetsDetailles[0]);
    component.selectedProjetId.set(null);
    component.save();

    expect(detailleService.update).toHaveBeenCalledWith({
      ...projetsDetailles[0],
      projet: undefined,
    });
    expect(detailleService.add).not.toHaveBeenCalled();
    expect(detailleService.getAll).toHaveBeenCalledOnce();
    expect(component.showForm()).toBe(false);
  });

  it('deletes only after confirmation and reloads after deletion', () => {
    const confirmSpy = vi.spyOn(globalThis, 'confirm');

    confirmSpy.mockReturnValue(false);
    component.delete(1);
    expect(detailleService.delete).not.toHaveBeenCalled();

    confirmSpy.mockReturnValue(true);
    component.delete(1);
    expect(detailleService.delete).toHaveBeenCalledWith(1);
    expect(detailleService.getAll).toHaveBeenCalledOnce();
  });
});
