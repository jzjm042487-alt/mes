
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer6126partouthistoryTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer6126partouthistoryRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer6126partouthistoryRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer6126partouthistoryTranslateResolveService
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

export class Modalcontainer6126partouthistoryPartOuthistoryRoutingModule {}
