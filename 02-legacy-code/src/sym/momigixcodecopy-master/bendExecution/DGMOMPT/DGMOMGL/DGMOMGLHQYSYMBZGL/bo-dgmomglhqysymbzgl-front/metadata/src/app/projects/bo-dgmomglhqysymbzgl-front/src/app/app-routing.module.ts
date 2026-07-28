import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMGLHQYSYMBZGLForm', loadChildren:'./dgmomglhqysymbzglform/dgmomglhqysymbzglform#DGMOMGLHQYSYMBZGLFormModule'},
  { path: 'DGMOMGLSYMBZGLWHForm', loadChildren:'./dgmomglsymbzglwhform/dgmomglsymbzglwhform#DGMOMGLSYMBZGLWHFormModule'},
  { path: 'DGMOMGLSYMBZGLGLYHForm', loadChildren:'./dgmomglsymbzglglyhform/dgmomglsymbzglglyhform#DGMOMGLSYMBZGLGLYHFormModule'},
  { path: 'DGMOMGLHQYBZXZGLList', loadChildren:'./dgmomglhqybzxzgllist/dgmomglhqybzxzgllist#DGMOMGLHQYBZXZGLListModule'},
  { path: 'DGMOMGLHQYBZXZGLRYList', loadChildren:'./dgmomglhqybzxzglrylist/dgmomglhqybzxzglrylist#DGMOMGLHQYBZXZGLRYListModule'},
  { path: 'AboutUsersList', loadChildren:'./aboutuserslist/aboutuserslist#AboutUsersListModule'},
  { path: 'BZGLList', loadChildren:'./bzgllist/bzgllist#BZGLListModule'},
  { path: 'userConnectCard', loadChildren:'./userconnectcard/userconnectcard#userConnectCardModule'},
  { path: 'WorkshopProMainWH', loadChildren:'./workshoppromainwh/workshoppromainwh#WorkshopProMainWHModule'},
  { path: 'WorkProcessmainCard', loadChildren:'./workprocessmaincard/workprocessmaincard#WorkProcessmainCardModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }