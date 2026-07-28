
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer0366tkwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer0366tkwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer0366tkwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer0366tkwhTranslateResolveService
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

export class Modalcontainer0366tkwhTKWHRoutingModule {}
