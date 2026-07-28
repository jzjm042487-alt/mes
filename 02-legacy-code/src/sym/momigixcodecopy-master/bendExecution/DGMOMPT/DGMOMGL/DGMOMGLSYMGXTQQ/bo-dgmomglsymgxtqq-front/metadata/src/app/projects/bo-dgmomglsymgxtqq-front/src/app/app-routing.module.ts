import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'bbgxtqqlist', loadChildren:'./bbgxtqqlist/bbgxtqqlist#bbgxtqqlistModule'},
  { path: 'blgxtqqcard', loadChildren:'./blgxtqqcard/blgxtqqcard#blgxtqqcardModule'},
  { path: 'JCGXTTQLB', loadChildren:'./jcgxttqlb/jcgxttqlb#JCGXTTQLBModule'},
  { path: 'JCGXTTQWH', loadChildren:'./jcgxttqwh/jcgxttqwh#JCGXTTQWHModule'},
  { path: 'WGTQQList', loadChildren:'./wgtqqlist/wgtqqlist#WGTQQListModule'},
  { path: 'ZPGXTQQList', loadChildren:'./zpgxtqqlist/zpgxtqqlist#ZPGXTQQListModule'},
  { path: 'ZPGXTQQWH', loadChildren:'./zpgxtqqwh/zpgxtqqwh#ZPGXTQQWHModule'},
  { path: 'sytqqlist', loadChildren:'./sytqqlist/sytqqlist#sytqqlistModule'},
  { path: 'syttqcard', loadChildren:'./syttqcard/syttqcard#syttqcardModule'},
  { path: 'ybgxtqqlist', loadChildren:'./ybgxtqqlist/ybgxtqqlist#ybgxtqqlistModule'},
  { path: 'ybgxtqqcard', loadChildren:'./ybgxtqqcard/ybgxtqqcard#ybgxtqqcardModule'},
  { path: 'rclgxtqqlist', loadChildren:'./rclgxtqqlist/rclgxtqqlist#rclgxtqqlistModule'},
  { path: 'rclgxtqqcard', loadChildren:'./rclgxtqqcard/rclgxtqqcard#rclgxtqqcardModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }