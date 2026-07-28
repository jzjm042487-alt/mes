
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer1186ydyszwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer1186ydyszwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer1186ydyszwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer1186ydyszwhTranslateResolveService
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

export class Modalcontainer1186ydyszwhYDYSZWHRoutingModule {}
