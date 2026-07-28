import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'HqyReportWindow', loadChildren:'./hqyreportwindow/hqyreportwindow#HqyReportWindowModule'},
  { path: 'HqyReportWork', loadChildren:'./hqyreportwork/hqyreportwork#HqyReportWorkModule'},
  { path: 'MomReportingEquipment', loadChildren:'./momreportingequipment/momreportingequipment#MomReportingEquipmentModule'},
  { path: 'ReportDeviceCon', loadChildren:'./reportdevicecon/reportdevicecon#ReportDeviceConModule'},
  { path: 'ReportDevicewin', loadChildren:'./reportdevicewin/reportdevicewin#ReportDevicewinModule'},
  { path: 'selectReportUser', loadChildren:'./selectreportuser/selectreportuser#selectReportUserModule'},
  { path: 'MajorProcessManagementList', loadChildren:'./majorprocessmanagementlist/majorprocessmanagementlist#MajorProcessManagementListModule'},
  { path: 'GSTZLIST', loadChildren:'./gstzlist/gstzlist#GSTZLISTModule'},
  { path: 'GSTZWH', loadChildren:'./gstzwh/gstzwh#GSTZWHModule'},
  { path: 'GSTZSHLIST', loadChildren:'./gstzshlist/gstzshlist#GSTZSHLISTModule'},
  { path: 'GSSHList', loadChildren:'./gsshlist/gsshlist#GSSHListModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }