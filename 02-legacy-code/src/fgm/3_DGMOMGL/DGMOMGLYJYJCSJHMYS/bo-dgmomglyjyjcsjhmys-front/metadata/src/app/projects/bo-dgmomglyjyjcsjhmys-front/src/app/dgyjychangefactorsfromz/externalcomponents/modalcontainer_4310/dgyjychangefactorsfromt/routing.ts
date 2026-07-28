
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer4310dgyjychangefactorsfromtTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer4310dgyjychangefactorsfromtRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer4310dgyjychangefactorsfromtRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer4310dgyjychangefactorsfromtTranslateResolveService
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

export class Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsFromTRoutingModule {}
