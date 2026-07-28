
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer6460ljrkwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer6460ljrkwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer6460ljrkwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer6460ljrkwhTranslateResolveService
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

export class Modalcontainer6460ljrkwhLJRKWHRoutingModule {}
