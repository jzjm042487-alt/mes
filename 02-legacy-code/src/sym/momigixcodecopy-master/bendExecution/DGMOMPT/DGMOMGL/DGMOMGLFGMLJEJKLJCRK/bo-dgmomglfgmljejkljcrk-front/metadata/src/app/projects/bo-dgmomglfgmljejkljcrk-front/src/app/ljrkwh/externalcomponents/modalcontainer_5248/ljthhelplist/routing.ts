
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer5248ljthhelplistTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer5248ljthhelplistRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer5248ljthhelplistRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer5248ljthhelplistTranslateResolveService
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

export class Modalcontainer5248ljthhelplistLJTHHelpListRoutingModule {}
