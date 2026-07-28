
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer8700ljthhelplistTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer8700ljthhelplistRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer8700ljthhelplistRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer8700ljthhelplistTranslateResolveService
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

export class Modalcontainer8700ljthhelplistLJTHHelpListRoutingModule {}
