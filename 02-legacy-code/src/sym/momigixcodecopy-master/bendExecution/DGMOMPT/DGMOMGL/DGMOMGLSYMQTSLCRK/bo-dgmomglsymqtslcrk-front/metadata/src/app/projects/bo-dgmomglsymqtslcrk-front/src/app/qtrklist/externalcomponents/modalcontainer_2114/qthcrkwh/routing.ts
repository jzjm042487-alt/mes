
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer2114qthcrkwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer2114qthcrkwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer2114qthcrkwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer2114qthcrkwhTranslateResolveService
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

export class Modalcontainer2114qthcrkwhQTHCRKWHRoutingModule {}
