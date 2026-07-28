import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'WeldMateSubstitut', loadChildren:'./weldmatesubstitut/weldmatesubstitut#WeldMateSubstitutModule'},
  { path: 'DesignatedWeldingMaterialSubstitution', loadChildren:'./designatedweldingmaterialsubstitution/designatedweldingmaterialsubstitution#DesignatedWeldingMaterialSubstitutionModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }