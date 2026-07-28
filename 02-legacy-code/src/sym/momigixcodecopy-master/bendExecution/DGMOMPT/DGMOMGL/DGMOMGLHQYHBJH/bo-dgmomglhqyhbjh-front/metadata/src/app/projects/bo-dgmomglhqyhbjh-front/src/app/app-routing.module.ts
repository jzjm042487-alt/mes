import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'bakingPlan', loadChildren:'./bakingplan/bakingplan#bakingPlanModule'},
  { path: 'bakingPlanWH', loadChildren:'./bakingplanwh/bakingplanwh#bakingPlanWHModule'},
  { path: 'DGMOMGLHQYHBJHMB', loadChildren:'./dgmomglhqyhbjhmb/dgmomglhqyhbjhmb#DGMOMGLHQYHBJHMBModule'},
  { path: 'DGMOMGLHQYHBJHMBList', loadChildren:'./dgmomglhqyhbjhmblist/dgmomglhqyhbjhmblist#DGMOMGLHQYHBJHMBListModule'},
  { path: 'DedicatedQuantityList', loadChildren:'./dedicatedquantitylist/dedicatedquantitylist#DedicatedQuantityListModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }