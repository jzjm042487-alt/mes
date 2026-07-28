
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer3678pcsjwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer3678pcsjwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer3678pcsjwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer3678pcsjwhTranslateResolveService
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

export class Modalcontainer3678pcsjwhPCSJWHRoutingModule {}
