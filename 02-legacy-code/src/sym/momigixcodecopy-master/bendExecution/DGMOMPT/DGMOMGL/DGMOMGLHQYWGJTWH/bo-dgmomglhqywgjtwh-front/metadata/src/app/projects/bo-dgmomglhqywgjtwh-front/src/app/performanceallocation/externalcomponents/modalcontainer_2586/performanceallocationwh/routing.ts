
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer2586performanceallocationwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer2586performanceallocationwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer2586performanceallocationwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer2586performanceallocationwhTranslateResolveService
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

export class Modalcontainer2586performanceallocationwhPerformanceAllocationWHRoutingModule {}
