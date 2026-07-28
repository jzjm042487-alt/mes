import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMGLSYMPDWH', loadChildren:'./dgmomglsympdwh/dgmomglsympdwh#DGMOMGLSYMPDWHModule'},
  { path: 'DGMOMGLSYMPDRW', loadChildren:'./dgmomglsympdrw/dgmomglsympdrw#DGMOMGLSYMPDRWModule'},
  { path: 'DGMOMGLSYMPDMX', loadChildren:'./dgmomglsympdmx/dgmomglsympdmx#DGMOMGLSYMPDMXModule'},
  { path: 'DGMOMGLHQYPDMX', loadChildren:'./dgmomglhqypdmx/dgmomglhqypdmx#DGMOMGLHQYPDMXModule'},
  { path: 'DGMOMGLHQYPDMXForm', loadChildren:'./dgmomglhqypdmxform/dgmomglhqypdmxform#DGMOMGLHQYPDMXFormModule'},
  { path: 'PDZXMXWH', loadChildren:'./pdzxmxwh/pdzxmxwh#PDZXMXWHModule'},
  { path: 'PDZXList', loadChildren:'./pdzxlist/pdzxlist#PDZXListModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }