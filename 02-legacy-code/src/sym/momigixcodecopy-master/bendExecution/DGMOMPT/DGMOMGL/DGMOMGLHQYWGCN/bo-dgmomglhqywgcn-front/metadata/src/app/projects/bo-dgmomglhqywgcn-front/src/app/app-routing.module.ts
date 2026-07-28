import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'DGMOMGLHQYWGCNList', loadChildren:'./dgmomglhqywgcnlist/dgmomglhqywgcnlist#DGMOMGLHQYWGCNListModule'},
  { path: 'sycnjcsjlist', loadChildren:'./sycnjcsjlist/sycnjcsjlist#sycnjcsjlistModule'},
  { path: 'sycnjcsjcard', loadChildren:'./sycnjcsjcard/sycnjcsjcard#sycnjcsjcardModule'},
  { path: 'ybcnjcsjlist', loadChildren:'./ybcnjcsjlist/ybcnjcsjlist#ybcnjcsjlistModule'},
  { path: 'ybcnjcsjcard', loadChildren:'./ybcnjcsjcard/ybcnjcsjcard#ybcnjcsjcardModule'},
  { path: 'rclcnjcsjlist', loadChildren:'./rclcnjcsjlist/rclcnjcsjlist#rclcnjcsjlistModule'},
  { path: 'rclcnjcsjcard', loadChildren:'./rclcnjcsjcard/rclcnjcsjcard#rclcnjcsjcardModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }