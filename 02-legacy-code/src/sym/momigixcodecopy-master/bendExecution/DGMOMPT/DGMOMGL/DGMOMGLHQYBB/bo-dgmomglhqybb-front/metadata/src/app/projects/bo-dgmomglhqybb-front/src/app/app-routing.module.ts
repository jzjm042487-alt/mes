import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'InventoryQuery', loadChildren:'./inventoryquery/inventoryquery#InventoryQueryModule'},
  { path: 'LocationInventory', loadChildren:'./locationinventory/locationinventory#LocationInventoryModule'},
  { path: 'InventoryAlert', loadChildren:'./inventoryalert/inventoryalert#InventoryAlertModule'},
  { path: 'OverdueQuerySYM', loadChildren:'./overduequerysym/overduequerysym#OverdueQuerySYMModule'},
  { path: 'DGMOMGLHQYCKYJPZCard', loadChildren:'./dgmomglhqyckyjpzcard/dgmomglhqyckyjpzcard#DGMOMGLHQYCKYJPZCardModule'},
  { path: 'QISCQTS', loadChildren:'./qiscqts/qiscqts#QISCQTSModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }