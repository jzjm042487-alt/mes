import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'ZZPConfiglist', loadChildren:'./zzpconfiglist/zzpconfiglist#ZZPConfiglistModule'},
  { path: 'ZZPConfigcard', loadChildren:'./zzpconfigcard/zzpconfigcard#ZZPConfigcardModule'},
  { path: 'JCYQPZList', loadChildren:'./jcyqpzlist/jcyqpzlist#JCYQPZListModule'},
  { path: 'FixedWeldPerCo', loadChildren:'./fixedweldperco/fixedweldperco#FixedWeldPerCoModule'},
  { path: 'KeyProcessManagehqylist', loadChildren:'./keyprocessmanagehqylist/keyprocessmanagehqylist#KeyProcessManagehqylistModule'},
  { path: 'DGMOMGLSYMCKZKRWLIST', loadChildren:'./dgmomglsymckzkrwlist/dgmomglsymckzkrwlist#DGMOMGLSYMCKZKRWLISTModule'},
  { path: 'DGMOMGLSYMXZRYList', loadChildren:'./dgmomglsymxzrylist/dgmomglsymxzrylist#DGMOMGLSYMXZRYListModule'},
  { path: 'DGMOMGLSYMZJBGLJPZList', loadChildren:'./dgmomglsymzjbgljpzlist/dgmomglsymzjbgljpzlist#DGMOMGLSYMZJBGLJPZListModule'},
  { path: 'DGMOMGLHQYYDDZBList', loadChildren:'./dgmomglhqyyddzblist/dgmomglhqyyddzblist#DGMOMGLHQYYDDZBListModule'},
  { path: 'PCJCSJWHList', loadChildren:'./pcjcsjwhlist/pcjcsjwhlist#PCJCSJWHListModule'},
  { path: 'PCSJWH', loadChildren:'./pcsjwh/pcsjwh#PCSJWHModule'},
  { path: 'DGMOMGLHQYWTQDFKList', loadChildren:'./dgmomglhqywtqdfklist/dgmomglhqywtqdfklist#DGMOMGLHQYWTQDFKListModule'},
  { path: 'WTQDFKWH104', loadChildren:'./wtqdfkwh104/wtqdfkwh104#WTQDFKWH104Module'},
  { path: 'WTQDFKList104', loadChildren:'./wtqdfklist104/wtqdfklist104#WTQDFKList104Module'},
  { path: 'BGSPList', loadChildren:'./bgsplist/bgsplist#BGSPListModule'},
  { path: 'RCLLCZCBList', loadChildren:'./rcllczcblist/rcllczcblist#RCLLCZCBListModule'},
  { path: 'ZLXCLList', loadChildren:'./zlxcllist/zlxcllist#ZLXCLListModule'},
  { path: 'HCGYBSPCK', loadChildren:'./hcgybspck/hcgybspck#HCGYBSPCKModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }