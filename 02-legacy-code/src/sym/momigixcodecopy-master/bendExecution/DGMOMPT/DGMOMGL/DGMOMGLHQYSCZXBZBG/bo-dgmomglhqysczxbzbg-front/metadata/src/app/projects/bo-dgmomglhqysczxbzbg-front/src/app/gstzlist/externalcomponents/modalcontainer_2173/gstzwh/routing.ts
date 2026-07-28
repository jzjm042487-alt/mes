
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer2173gstzwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer2173gstzwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer2173gstzwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer2173gstzwhTranslateResolveService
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

export class Modalcontainer2173gstzwhGSTZWHRoutingModule {}
