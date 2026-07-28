
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer2735qthcviewTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer2735qthcviewRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer2735qthcviewRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer2735qthcviewTranslateResolveService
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

export class Modalcontainer2735qthcviewQTHCVIEWRoutingModule {}
