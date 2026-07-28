import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DgYjylineManagementFromZ', loadChildren:'./dgyjylinemanagementfromz/dgyjylinemanagementfromz#DgYjylineManagementFromZModule'},
  { path: 'DgYjylineManagementFromT', loadChildren:'./dgyjylinemanagementfromt/dgyjylinemanagementfromt#DgYjylineManagementFromTModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }