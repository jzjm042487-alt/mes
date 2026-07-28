
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Externalcontainer2751partslistinventoryTranslateResolveService } from './lang/lang-pipe';
import { Externalcontainer2751partslistinventoryRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Externalcontainer2751partslistinventoryRootComponent,
        children: [
        ],
        resolve: {
            'translate': Externalcontainer2751partslistinventoryTranslateResolveService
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

export class Externalcontainer2751partslistinventoryPartsListInventoryRoutingModule {}
