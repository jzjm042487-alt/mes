import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
const routes: Routes = [
  { path: 'GJGZJYHHJLList', loadChildren:'./gjgzjyhhjllist/gjgzjyhhjllist#GJGZJYHHJLListModule'},
  { path: 'GJGZJCXXLIST', loadChildren:'./gjgzjcxxlist/gjgzjcxxlist#GJGZJCXXLISTModule'},
  { path: 'GjgzcrkList', loadChildren:'./gjgzcrklist/gjgzcrklist#GjgzcrkListModule'},
  { path: 'GJGZDCLDJ', loadChildren:'./gjgzdcldj/gjgzdcldj#GJGZDCLDJModule'},
  { path: 'GJGZSP', loadChildren:'./gjgzsp/gjgzsp#GJGZSPModule'},
  { path: 'ToolWaitDataview', loadChildren:'./toolwaitdataview/toolwaitdataview#ToolWaitDataviewModule'}
];
@NgModule({
    imports: [RouterModule.forRoot(routes, { useHash: true })],
    exports: [RouterModule]
})
export class AppRoutingModule { }