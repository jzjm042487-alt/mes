import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'GCJMHQYGSGLForm', loadChildren:'./gcjmhqygsglform/gcjmhqygsglform#GCJMHQYGSGLFormModule'},
  { path: 'GCJMSYMGCGLForm', loadChildren:'./gcjmsymgcglform/gcjmsymgcglform#GCJMSYMGCGLFormModule'},
  { path: 'GSGLHqyCardForm', loadChildren:'./gsglhqycardform/gsglhqycardform#GSGLHqyCardFormModule'},
  { path: 'GCJMSYMGCGLWHForm', loadChildren:'./gcjmsymgcglwhform/gcjmsymgcglwhform#GCJMSYMGCGLWHFormModule'},
  { path: 'GCJMSYMCQGLForm', loadChildren:'./gcjmsymcqglform/gcjmsymcqglform#GCJMSYMCQGLFormModule'},
  { path: 'GCJMSYMCQGLWHForm', loadChildren:'./gcjmsymcqglwhform/gcjmsymcqglwhform#GCJMSYMCQGLWHFormModule'},
  { path: 'GCJMSYMQYGLForm', loadChildren:'./gcjmsymqyglform/gcjmsymqyglform#GCJMSYMQYGLFormModule'},
  { path: 'GCJMSYMQYGLWHForm', loadChildren:'./gcjmsymqyglwhform/gcjmsymqyglwhform#GCJMSYMQYGLWHFormModule'},
  { path: 'GCJMHQYJDGL', loadChildren:'./gcjmhqyjdgl/gcjmhqyjdgl#GCJMHQYJDGLModule'},
  { path: 'GCJMHQYJDGLCardForm', loadChildren:'./gcjmhqyjdglcardform/gcjmhqyjdglcardform#GCJMHQYJDGLCardFormModule'},
  { path: 'GCJMhqyGZZXMa', loadChildren:'./gcjmhqygzzxma/gcjmhqygzzxma#GCJMhqyGZZXMaModule'},
  { path: 'GCJMhqyGZZXWHs', loadChildren:'./gcjmhqygzzxwhs/gcjmhqygzzxwhs#GCJMhqyGZZXWHsModule'},
  { path: 'DGMOMHQYMGGList', loadChildren:'./dgmomhqymgglist/dgmomhqymgglist#DGMOMHQYMGGListModule'},
  { path: 'HQYTypesOfDefects', loadChildren:'./hqytypesofdefects/hqytypesofdefects#HQYTypesOfDefectsModule'},
  { path: 'Typesofdefectscard', loadChildren:'./typesofdefectscard/typesofdefectscard#TypesofdefectscardModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }