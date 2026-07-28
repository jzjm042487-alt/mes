
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer8626partinehistoryTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer8626partinehistoryRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer8626partinehistoryRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer8626partinehistoryTranslateResolveService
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

export class Modalcontainer8626partinehistoryPartInehistoryRoutingModule {}
