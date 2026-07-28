
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer5640movestorewhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer5640movestorewhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer5640movestorewhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer5640movestorewhTranslateResolveService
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

export class Modalcontainer5640movestorewhMoveStoreWHRoutingModule {}
