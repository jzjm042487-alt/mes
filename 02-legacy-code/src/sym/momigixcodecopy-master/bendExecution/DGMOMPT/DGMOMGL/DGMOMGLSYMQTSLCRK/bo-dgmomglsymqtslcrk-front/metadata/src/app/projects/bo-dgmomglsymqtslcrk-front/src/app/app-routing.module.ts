import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'QTHCRKWH', loadChildren:'./qthcrkwh/qthcrkwh#QTHCRKWHModule'},
  { path: 'QTRKLIST', loadChildren:'./qtrklist/qtrklist#QTRKLISTModule'},
  { path: 'QTCKLIST', loadChildren:'./qtcklist/qtcklist#QTCKLISTModule'},
  { path: 'QTHCRKTAB', loadChildren:'./qthcrktab/qthcrktab#QTHCRKTABModule'},
  { path: 'TQCKWH', loadChildren:'./tqckwh/tqckwh#TQCKWHModule'},
  { path: 'QTHCVIEW', loadChildren:'./qthcview/qthcview#QTHCVIEWModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }