
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer6512gcjmhqygzzxwhsTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer6512gcjmhqygzzxwhsRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer6512gcjmhqygzzxwhsRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer6512gcjmhqygzzxwhsTranslateResolveService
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

export class Modalcontainer6512gcjmhqygzzxwhsGCJMhqyGZZXWHsRoutingModule {}
