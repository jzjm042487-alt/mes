
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer7797dedicatedquantitylistTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer7797dedicatedquantitylistRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer7797dedicatedquantitylistRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer7797dedicatedquantitylistTranslateResolveService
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

export class Modalcontainer7797dedicatedquantitylistDedicatedQuantityListRoutingModule {}
