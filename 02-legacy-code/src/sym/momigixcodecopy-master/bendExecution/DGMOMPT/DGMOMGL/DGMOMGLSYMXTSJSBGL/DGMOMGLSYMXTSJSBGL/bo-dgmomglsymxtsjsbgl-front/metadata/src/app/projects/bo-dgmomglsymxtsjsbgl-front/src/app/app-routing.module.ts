import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMGLSYMXTSJSBLXForm', loadChildren:'./dgmomglsymxtsjsblxform/dgmomglsymxtsjsblxform#DGMOMGLSYMXTSJSBLXFormModule'},
  { path: 'DGMOMGLSYMXTSJSBTZForm', loadChildren:'./dgmomglsymxtsjsbtzform/dgmomglsymxtsjsbtzform#DGMOMGLSYMXTSJSBTZFormModule'},
  { path: 'DGMOMGLSYMXTSJSBTZCarfForm', loadChildren:'./dgmomglsymxtsjsbtzcarfform/dgmomglsymxtsjsbtzcarfform#DGMOMGLSYMXTSJSBTZCarfFormModule'},
  { path: 'DGMOMGLSBZDForm', loadChildren:'./dgmomglsbzdform/dgmomglsbzdform#DGMOMGLSBZDFormModule'},
  { path: 'DGMOMGLHQYSBCNXQCard', loadChildren:'./dgmomglhqysbcnxqcard/dgmomglhqysbcnxqcard#DGMOMGLHQYSBCNXQCardModule'},
  { path: 'DGMOMGLHQySBCN', loadChildren:'./dgmomglhqysbcn/dgmomglhqysbcn#DGMOMGLHQySBCNModule'},
  { path: 'DGMOMGLSYMXTSJSBLXWHForm', loadChildren:'./dgmomglsymxtsjsblxwhform/dgmomglsymxtsjsblxwhform#DGMOMGLSYMXTSJSBLXWHFormModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }