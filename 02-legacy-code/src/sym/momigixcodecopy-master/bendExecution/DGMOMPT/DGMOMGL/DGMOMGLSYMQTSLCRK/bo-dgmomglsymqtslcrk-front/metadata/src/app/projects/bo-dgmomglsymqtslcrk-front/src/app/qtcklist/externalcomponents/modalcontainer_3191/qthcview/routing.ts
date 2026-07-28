
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer3191qthcviewTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer3191qthcviewRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer3191qthcviewRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer3191qthcviewTranslateResolveService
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

export class Modalcontainer3191qthcviewQTHCVIEWRoutingModule {}
