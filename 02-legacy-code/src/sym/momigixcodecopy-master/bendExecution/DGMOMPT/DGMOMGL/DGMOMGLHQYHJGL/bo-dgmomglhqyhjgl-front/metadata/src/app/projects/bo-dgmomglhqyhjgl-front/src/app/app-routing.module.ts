import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMGLSYMHJGL', loadChildren:'./dgmomglsymhjgl/dgmomglsymhjgl#DGMOMGLSYMHJGLModule'},
  { path: 'DGMOMGLSYMKCMX', loadChildren:'./dgmomglsymkcmx/dgmomglsymkcmx#DGMOMGLSYMKCMXModule'},
  { path: 'DGMOMGLSYMHJGLWH', loadChildren:'./dgmomglsymhjglwh/dgmomglsymhjglwh#DGMOMGLSYMHJGLWHModule'},
  { path: 'DGMOMGLHQYHBJLK', loadChildren:'./dgmomglhqyhbjlk/dgmomglhqyhbjlk#DGMOMGLHQYHBJLKModule'},
  { path: 'StartbakingTime', loadChildren:'./startbakingtime/startbakingtime#StartbakingTimeModule'},
  { path: 'EndbakinTime', loadChildren:'./endbakintime/endbakintime#EndbakinTimeModule'},
  { path: 'DGMOMGLHQYHBJLKGZY', loadChildren:'./dgmomglhqyhbjlkgzy/dgmomglhqyhbjlkgzy#DGMOMGLHQYHBJLKGZYModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }