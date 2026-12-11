import { describe, expect, it } from 'vitest';
import { EntreprisesComponent } from './pages/entreprises/entreprises';
import { EquipesComponent } from './pages/equipes/equipes';
import { ProjetsDetaillesComponent } from './pages/projets-detailles/projets-detailles';
import { ProjetsComponent } from './pages/projets/projets';
import { routes } from './app.routes';

describe('routes', () => {
  it('redirects the root and exposes each management page', () => {
    expect(routes[0]).toMatchObject({
      path: '',
      redirectTo: 'entreprises',
      pathMatch: 'full',
    });
    expect(routes.slice(1).map(({ path, component }) => [path, component])).toEqual([
      ['entreprises', EntreprisesComponent],
      ['equipes', EquipesComponent],
      ['projets', ProjetsComponent],
      ['projets-detailles', ProjetsDetaillesComponent],
    ]);
  });
});
