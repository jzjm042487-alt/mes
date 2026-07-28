import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'WeldDiagramParam', loadChildren:'./welddiagramparam/welddiagramparam#WeldDiagramParamModule'},
  { path: 'WeldDiagramParamWH', loadChildren:'./welddiagramparamwh/welddiagramparamwh#WeldDiagramParamWHModule'},
  { path: 'SketchLibrary', loadChildren:'./sketchlibrary/sketchlibrary#SketchLibraryModule'},
  { path: 'SketchLibraryWH', loadChildren:'./sketchlibrarywh/sketchlibrarywh#SketchLibraryWHModule'},
  { path: 'DGMOMGLHQYZPJTTK', loadChildren:'./dgmomglhqyzpjttk/dgmomglhqyzpjttk#DGMOMGLHQYZPJTTKModule'},
  { path: 'DGMOMGLHQYZPJTWH', loadChildren:'./dgmomglhqyzpjtwh/dgmomglhqyzpjtwh#DGMOMGLHQYZPJTWHModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }