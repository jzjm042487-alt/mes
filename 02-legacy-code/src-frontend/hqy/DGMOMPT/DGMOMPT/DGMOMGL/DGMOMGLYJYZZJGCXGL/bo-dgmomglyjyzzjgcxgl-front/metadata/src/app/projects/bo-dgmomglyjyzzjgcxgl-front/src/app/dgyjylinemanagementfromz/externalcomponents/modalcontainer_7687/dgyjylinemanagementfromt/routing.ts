
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer7687dgyjylinemanagementfromtRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer7687dgyjylinemanagementfromtRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService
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

export class Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTRoutingModule {}
