import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DgYjyChangeFactorsFromZ', loadChildren:'./dgyjychangefactorsfromz/dgyjychangefactorsfromz#DgYjyChangeFactorsFromZModule'},
  { path: 'DgYjyChangeFactorsFromT', loadChildren:'./dgyjychangefactorsfromt/dgyjychangefactorsfromt#DgYjyChangeFactorsFromTModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }