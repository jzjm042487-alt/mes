import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMGLSYMPBJHGLForm', loadChildren:'./dgmomglsympbjhglform/dgmomglsympbjhglform#DGMOMGLSYMPBJHGLFormModule'},
  { path: 'DGMOMGLHqyPBJHWH', loadChildren:'./dgmomglhqypbjhwh/dgmomglhqypbjhwh#DGMOMGLHqyPBJHWHModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }