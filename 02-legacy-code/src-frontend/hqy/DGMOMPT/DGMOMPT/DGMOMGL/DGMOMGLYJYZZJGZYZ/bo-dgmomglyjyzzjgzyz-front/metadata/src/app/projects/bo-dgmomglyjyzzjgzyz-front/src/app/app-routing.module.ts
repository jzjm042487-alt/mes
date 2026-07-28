import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMGLYJYZYZFromZ', loadChildren:'./dgmomglyjyzyzfromz/dgmomglyjyzyzfromz#DGMOMGLYJYZYZFromZModule'},
  { path: 'DGMOMGLYJYZYZFromT', loadChildren:'./dgmomglyjyzyzfromt/dgmomglyjyzyzfromt#DGMOMGLYJYZYZFromTModule'},
  { path: 'yjygsdgxzb', loadChildren:'./yjygsdgxzb/yjygsdgxzb#yjygsdgxzbModule'},
  { path: 'yjygsdgxcard', loadChildren:'./yjygsdgxcard/yjygsdgxcard#yjygsdgxcardModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }