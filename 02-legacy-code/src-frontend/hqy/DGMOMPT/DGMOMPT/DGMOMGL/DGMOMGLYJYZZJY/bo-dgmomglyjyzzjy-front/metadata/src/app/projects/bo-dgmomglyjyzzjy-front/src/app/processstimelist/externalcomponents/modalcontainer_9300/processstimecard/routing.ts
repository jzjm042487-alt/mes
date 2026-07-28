
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer9300processstimecardTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer9300processstimecardRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer9300processstimecardRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer9300processstimecardTranslateResolveService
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

export class Modalcontainer9300processstimecardProcesssTimeCardRoutingModule {}
