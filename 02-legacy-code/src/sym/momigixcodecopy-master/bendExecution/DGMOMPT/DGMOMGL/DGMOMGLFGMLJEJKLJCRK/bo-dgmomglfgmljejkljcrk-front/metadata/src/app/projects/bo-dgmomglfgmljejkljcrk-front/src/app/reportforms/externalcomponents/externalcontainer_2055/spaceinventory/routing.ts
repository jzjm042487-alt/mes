
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Externalcontainer2055spaceinventoryTranslateResolveService } from './lang/lang-pipe';
import { Externalcontainer2055spaceinventoryRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Externalcontainer2055spaceinventoryRootComponent,
        children: [
        ],
        resolve: {
            'translate': Externalcontainer2055spaceinventoryTranslateResolveService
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

export class Externalcontainer2055spaceinventorySpaceInventoryRoutingModule {}
