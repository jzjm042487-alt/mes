
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer1383selectreportuserTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer1383selectreportuserRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer1383selectreportuserRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer1383selectreportuserTranslateResolveService
        }
    
    }
];

@NgModule({
    imports: [
        RouterModule.forChild(routes)
    ],
    exports: [
        RouterModule
    ]
})

export class Modalcontainer1383selectreportuserselectReportUserRoutingModule {}
