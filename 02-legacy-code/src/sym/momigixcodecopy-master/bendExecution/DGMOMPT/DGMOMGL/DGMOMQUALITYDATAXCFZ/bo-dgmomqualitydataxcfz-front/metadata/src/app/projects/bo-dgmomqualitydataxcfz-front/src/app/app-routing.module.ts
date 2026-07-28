import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMQUALITYDATAXCFZ', loadChildren:'./dgmomqualitydataxcfz/dgmomqualitydataxcfz#DGMOMQUALITYDATAXCFZModule'},
  { path: 'DGMOMQUALITYDATAXCFZWH', loadChildren:'./dgmomqualitydataxcfzwh/dgmomqualitydataxcfzwh#DGMOMQUALITYDATAXCFZWHModule'},
  { path: 'DGMOMQUALITYDATAXCFZEDIT', loadChildren:'./dgmomqualitydataxcfzedit/dgmomqualitydataxcfzedit#DGMOMQUALITYDATAXCFZEDITModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }