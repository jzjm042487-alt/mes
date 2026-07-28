
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer0695partreturnhistoryTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer0695partreturnhistoryRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer0695partreturnhistoryRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer0695partreturnhistoryTranslateResolveService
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

export class Modalcontainer0695partreturnhistoryPartReturnhistoryRoutingModule {}
