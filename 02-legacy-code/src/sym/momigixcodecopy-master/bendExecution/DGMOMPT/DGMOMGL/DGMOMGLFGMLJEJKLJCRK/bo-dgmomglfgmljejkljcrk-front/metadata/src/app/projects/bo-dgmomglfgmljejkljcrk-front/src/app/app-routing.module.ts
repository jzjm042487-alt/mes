import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'LJRK', loadChildren:'./ljrk/ljrk#LJRKModule'},
  { path: 'LJRKTAB', loadChildren:'./ljrktab/ljrktab#LJRKTABModule'},
  { path: 'LJCKTAB', loadChildren:'./ljcktab/ljcktab#LJCKTABModule'},
  { path: 'LJRKWH', loadChildren:'./ljrkwh/ljrkwh#LJRKWHModule'},
  { path: 'LJCKWH', loadChildren:'./ljckwh/ljckwh#LJCKWHModule'},
  { path: 'PartInehistory', loadChildren:'./partinehistory/partinehistory#PartInehistoryModule'},
  { path: 'PartOuthistory', loadChildren:'./partouthistory/partouthistory#PartOuthistoryModule'},
  { path: 'Returnstore', loadChildren:'./returnstore/returnstore#ReturnstoreModule'},
  { path: 'PartReturnhistory', loadChildren:'./partreturnhistory/partreturnhistory#PartReturnhistoryModule'},
  { path: 'LJTKWH', loadChildren:'./ljtkwh/ljtkwh#LJTKWHModule'},
  { path: 'DGMOMGLWJLJEJKLJYKMX', loadChildren:'./dgmomglwjljejkljykmx/dgmomglwjljejkljykmx#DGMOMGLWJLJEJKLJYKMXModule'},
  { path: 'InventoryInquiry', loadChildren:'./inventoryinquiry/inventoryinquiry#InventoryInquiryModule'},
  { path: 'SpaceInventory', loadChildren:'./spaceinventory/spaceinventory#SpaceInventoryModule'},
  { path: 'PartsListInventory', loadChildren:'./partslistinventory/partslistinventory#PartsListInventoryModule'},
  { path: 'MigrationTask', loadChildren:'./migrationtask/migrationtask#MigrationTaskModule'},
  { path: 'MoveStoreWH', loadChildren:'./movestorewh/movestorewh#MoveStoreWHModule'},
  { path: 'reportforms', loadChildren:'./reportforms/reportforms#reportformsModule'},
  { path: 'LJTHHelpList', loadChildren:'./ljthhelplist/ljthhelplist#LJTHHelpListModule'},
  { path: 'LJJYHHLIST', loadChildren:'./ljjyhhlist/ljjyhhlist#LJJYHHLISTModule'},
  { path: 'LJLYSQLIST', loadChildren:'./ljlysqlist/ljlysqlist#LJLYSQLISTModule'},
  { path: 'CSGLList', loadChildren:'./csgllist/csgllist#CSGLListModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }