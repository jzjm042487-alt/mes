import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DgYjyheatTreatmentZFrom', loadChildren:'./dgyjyheattreatmentzfrom/dgyjyheattreatmentzfrom#DgYjyheatTreatmentZFromModule'},
  { path: 'DgYjyheatTreatmentTFrom', loadChildren:'./dgyjyheattreatmenttfrom/dgyjyheattreatmenttfrom#DgYjyheatTreatmentTFromModule'},
  { path: 'DgYjyFurnaceRulesZFrom', loadChildren:'./dgyjyfurnaceruleszfrom/dgyjyfurnaceruleszfrom#DgYjyFurnaceRulesZFromModule'},
  { path: 'DgYjyFurnaceRulesTFrom', loadChildren:'./dgyjyfurnacerulestfrom/dgyjyfurnacerulestfrom#DgYjyFurnaceRulesTFromModule'},
  { path: 'DgYjyheatDeviceFromZ', loadChildren:'./dgyjyheatdevicefromz/dgyjyheatdevicefromz#DgYjyheatDeviceFromZModule'},
  { path: 'DgYjyheatDeviceFromT', loadChildren:'./dgyjyheatdevicefromt/dgyjyheatdevicefromt#DgYjyheatDeviceFromTModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }