
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer9279pdzxmxwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer9279pdzxmxwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer9279pdzxmxwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer9279pdzxmxwhTranslateResolveService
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

export class Modalcontainer9279pdzxmxwhPDZXMXWHRoutingModule {}
