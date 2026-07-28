import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMGLHQYJHCNList', loadChildren:'./dgmomglhqyjhcnlist/dgmomglhqyjhcnlist#DGMOMGLHQYJHCNListModule'},
  { path: 'DGMOMGLHQYJHCNWH', loadChildren:'./dgmomglhqyjhcnwh/dgmomglhqyjhcnwh#DGMOMGLHQYJHCNWHModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }