import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMGLYJYZZJYFromZ', loadChildren:'./dgmomglyjyzzjyfromz/dgmomglyjyzzjyfromz#DGMOMGLYJYZZJYFromZModule'},
  { path: 'DGMOMGLYJYZZJYFromT', loadChildren:'./dgmomglyjyzzjyfromt/dgmomglyjyzzjyfromt#DGMOMGLYJYZZJYFromTModule'},
  { path: 'ProcesssTimeList', loadChildren:'./processstimelist/processstimelist#ProcesssTimeListModule'},
  { path: 'ProcesssTimeCard', loadChildren:'./processstimecard/processstimecard#ProcesssTimeCardModule'},
  { path: 'steelballhqy', loadChildren:'./steelballhqy/steelballhqy#steelballhqyModule'},
  { path: 'WaterPreBranchFachqy', loadChildren:'./waterprebranchfachqy/waterprebranchfachqy#WaterPreBranchFachqyModule'},
  { path: 'DGMOMGLHQYSDGSPZ', loadChildren:'./dgmomglhqysdgspz/dgmomglhqysdgspz#DGMOMGLHQYSDGSPZModule'},
  { path: 'HQYSDGSPZCard', loadChildren:'./hqysdgspzcard/hqysdgspzcard#HQYSDGSPZCardModule'},
  { path: 'HQYDictionary', loadChildren:'./hqydictionary/hqydictionary#HQYDictionaryModule'},
  { path: 'HQYDictionaryCard', loadChildren:'./hqydictionarycard/hqydictionarycard#HQYDictionaryCardModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }