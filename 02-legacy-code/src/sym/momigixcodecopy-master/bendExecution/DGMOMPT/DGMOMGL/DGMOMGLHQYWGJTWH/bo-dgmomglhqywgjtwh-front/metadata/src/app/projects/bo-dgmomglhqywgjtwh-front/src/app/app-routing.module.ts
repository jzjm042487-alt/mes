import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMGLHQYWGJT', loadChildren:'./dgmomglhqywgjt/dgmomglhqywgjt#DGMOMGLHQYWGJTModule'},
  { path: 'DGMOMGLHQYWGJTCard', loadChildren:'./dgmomglhqywgjtcard/dgmomglhqywgjtcard#DGMOMGLHQYWGJTCardModule'},
  { path: 'InstructorUpFiles', loadChildren:'./instructorupfiles/instructorupfiles#InstructorUpFilesModule'},
  { path: 'filelist', loadChildren:'./filelist/filelist#filelistModule'},
  { path: 'PerformanceAllocation', loadChildren:'./performanceallocation/performanceallocation#PerformanceAllocationModule'},
  { path: 'PerformanceAllocationWH', loadChildren:'./performanceallocationwh/performanceallocationwh#PerformanceAllocationWHModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }