import { TestBed } from '@angular/core/testing';
import { of } from 'rxjs';
import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { Projet } from '../../models/projet.model';
import { ProjetService } from '../../services/projet.service';
import { ProjetsComponent } from './projets';

describe('ProjetsComponent', () => {
  const projets: Projet[] = [{ id: 1, sujet: 'Migration cloud' }];
  const service = {
    getAll: vi.fn(() => of(projets)),
    add: vi.fn((projet: Projet) => of(projet)),
    update: vi.fn((projet: Projet) => of(projet)),
    delete: vi.fn(() => of(void 0)),
  };
  let component: ProjetsComponent;

  beforeEach(() => {
    vi.clearAllMocks();
    TestBed.configureTestingModule({
      imports: [ProjetsComponent],
      providers: [{ provide: ProjetService, useValue: service }],
    });
    component = TestBed.createComponent(ProjetsComponent).componentInstance;
  });

  afterEach(() => vi.restoreAllMocks());

  it('loads projets on initialization and updates the signal', () => {
    component.ngOnInit();

    expect(service.getAll).toHaveBeenCalledOnce();
    expect(component.projets()).toEqual(projets);
  });

  it('opens a blank add form, updates the sujet and cancels it', () => {
    component.openAdd();
    component.update('sujet', 'New project');

    expect(component.current()).toEqual({ sujet: 'New project' });
    expect(component.editMode()).toBe(false);
    expect(component.showForm()).toBe(true);

    component.cancel();
    expect(component.showForm()).toBe(false);
  });

  it('copies a projet when entering edit mode', () => {
    component.edit(projets[0]);
    component.update('sujet', 'Updated project');

    expect(component.current()).toEqual({
      ...projets[0],
      sujet: 'Updated project',
    });
    expect(projets[0].sujet).toBe('Migration cloud');
    expect(component.editMode()).toBe(true);
    expect(component.showForm()).toBe(true);
  });

  it('adds a projet, reloads the list and closes the form', () => {
    component.openAdd();
    component.update('sujet', 'New project');
    component.save();

    expect(service.add).toHaveBeenCalledWith({ sujet: 'New project' });
    expect(service.update).not.toHaveBeenCalled();
    expect(service.getAll).toHaveBeenCalledOnce();
    expect(component.projets()).toEqual(projets);
    expect(component.showForm()).toBe(false);
  });

  it('updates a projet, reloads the list and closes the form', () => {
    component.edit(projets[0]);
    component.update('sujet', 'Updated project');
    component.save();

    expect(service.update).toHaveBeenCalledWith({
      ...projets[0],
      sujet: 'Updated project',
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
