import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMGLHQYCZGLForm', loadChildren:'./dgmomglhqyczglform/dgmomglhqyczglform#DGMOMGLHQYCZGLFormModule'},
  { path: 'DGMOMGLHQYCZZDForm', loadChildren:'./dgmomglhqyczzdform/dgmomglhqyczzdform#DGMOMGLHQYCZZDFormModule'},
  { path: 'DGMOMGLHQYCZGLWHForm', loadChildren:'./dgmomglhqyczglwhform/dgmomglhqyczglwhform#DGMOMGLHQYCZGLWHFormModule'},
  { path: 'YDYSZWH', loadChildren:'./ydyszwh/ydyszwh#YDYSZWHModule'},
  { path: 'YDYSZList', loadChildren:'./ydyszlist/ydyszlist#YDYSZListModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }