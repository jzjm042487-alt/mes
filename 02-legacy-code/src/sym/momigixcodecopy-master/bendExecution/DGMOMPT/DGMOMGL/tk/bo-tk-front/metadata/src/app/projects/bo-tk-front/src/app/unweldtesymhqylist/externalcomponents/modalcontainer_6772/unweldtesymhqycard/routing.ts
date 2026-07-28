
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer6772unweldtesymhqycardTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer6772unweldtesymhqycardRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer6772unweldtesymhqycardRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer6772unweldtesymhqycardTranslateResolveService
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

export class Modalcontainer6772unweldtesymhqycardUnWeldTesymhqyCardRoutingModule {}
