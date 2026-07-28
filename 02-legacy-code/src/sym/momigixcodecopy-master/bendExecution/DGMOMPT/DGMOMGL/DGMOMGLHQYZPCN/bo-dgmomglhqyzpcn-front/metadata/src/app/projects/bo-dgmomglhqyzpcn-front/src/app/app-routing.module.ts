import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMGLHQYZPCNList', loadChildren:'./dgmomglhqyzpcnlist/dgmomglhqyzpcnlist#DGMOMGLHQYZPCNListModule'},
  { path: 'DGMOMGLHQYZPCNWH', loadChildren:'./dgmomglhqyzpcnwh/dgmomglhqyzpcnwh#DGMOMGLHQYZPCNWHModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }