
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer4102hqysdgspzcardTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer4102hqysdgspzcardRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer4102hqysdgspzcardRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer4102hqysdgspzcardTranslateResolveService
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

export class Modalcontainer4102hqysdgspzcardHQYSDGSPZCardRoutingModule {}
