
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer0668welddiagramparamwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer0668welddiagramparamwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer0668welddiagramparamwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer0668welddiagramparamwhTranslateResolveService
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

export class Modalcontainer0668welddiagramparamwhWeldDiagramParamWHRoutingModule {}
