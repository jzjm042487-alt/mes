
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer8557hqydictionarycardTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer8557hqydictionarycardRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer8557hqydictionarycardRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer8557hqydictionarycardTranslateResolveService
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

export class Modalcontainer8557hqydictionarycardHQYDictionaryCardRoutingModule {}
