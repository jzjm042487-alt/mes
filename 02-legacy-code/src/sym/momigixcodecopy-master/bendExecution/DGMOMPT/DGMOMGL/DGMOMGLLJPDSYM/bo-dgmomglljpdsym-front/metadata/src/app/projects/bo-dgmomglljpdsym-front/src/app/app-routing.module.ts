import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'LJPDList', loadChildren:'./ljpdlist/ljpdlist#LJPDListModule'},
  { path: 'LJPDRWWH', loadChildren:'./ljpdrwwh/ljpdrwwh#LJPDRWWHModule'},
  { path: 'LJPDMXList', loadChildren:'./ljpdmxlist/ljpdmxlist#LJPDMXListModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }