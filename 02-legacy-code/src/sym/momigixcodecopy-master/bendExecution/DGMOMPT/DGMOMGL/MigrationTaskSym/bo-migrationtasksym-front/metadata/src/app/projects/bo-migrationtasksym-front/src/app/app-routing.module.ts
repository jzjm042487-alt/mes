import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMGLYKRW', loadChildren:'./dgmomglykrw/dgmomglykrw#DGMOMGLYKRWModule'},
  { path: 'DGMOMGLYKRWCard', loadChildren:'./dgmomglykrwcard/dgmomglykrwcard#DGMOMGLYKRWCardModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }