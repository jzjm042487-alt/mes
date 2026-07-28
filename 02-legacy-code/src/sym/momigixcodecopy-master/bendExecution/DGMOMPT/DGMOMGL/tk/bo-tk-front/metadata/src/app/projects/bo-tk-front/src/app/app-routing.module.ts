import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'TKList', loadChildren:'./tklist/tklist#TKListModule'},
  { path: 'TKWH', loadChildren:'./tkwh/tkwh#TKWHModule'},
  { path: 'TKSTJLList', loadChildren:'./tkstjllist/tkstjllist#TKSTJLListModule'},
  { path: 'TKSTJLMXWH', loadChildren:'./tkstjlmxwh/tkstjlmxwh#TKSTJLMXWHModule'},
  { path: 'UnWeldTesymhqyList', loadChildren:'./unweldtesymhqylist/unweldtesymhqylist#UnWeldTesymhqyListModule'},
  { path: 'UnWeldTesymhqyCard', loadChildren:'./unweldtesymhqycard/unweldtesymhqycard#UnWeldTesymhqyCardModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }