
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer0740tkstjlmxwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer0740tkstjlmxwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer0740tkstjlmxwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer0740tkstjlmxwhTranslateResolveService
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

export class Modalcontainer0740tkstjlmxwhTKSTJLMXWHRoutingModule {}
