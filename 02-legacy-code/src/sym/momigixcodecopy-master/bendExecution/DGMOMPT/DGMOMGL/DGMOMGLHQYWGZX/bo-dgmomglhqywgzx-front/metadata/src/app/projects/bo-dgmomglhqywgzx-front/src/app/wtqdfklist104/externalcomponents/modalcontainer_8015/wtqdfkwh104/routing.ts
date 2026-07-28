
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer8015wtqdfkwh104TranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer8015wtqdfkwh104RootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer8015wtqdfkwh104RootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer8015wtqdfkwh104TranslateResolveService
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

export class Modalcontainer8015wtqdfkwh104WTQDFKWH104RoutingModule {}
