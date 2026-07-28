
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer3945gstzwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer3945gstzwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer3945gstzwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer3945gstzwhTranslateResolveService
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

export class Modalcontainer3945gstzwhGSTZWHRoutingModule {}
