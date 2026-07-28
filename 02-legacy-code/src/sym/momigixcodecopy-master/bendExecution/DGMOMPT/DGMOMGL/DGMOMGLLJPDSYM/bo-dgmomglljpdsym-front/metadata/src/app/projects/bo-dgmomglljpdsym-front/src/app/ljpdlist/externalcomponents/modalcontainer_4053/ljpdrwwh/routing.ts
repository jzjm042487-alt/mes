
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer4053ljpdrwwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer4053ljpdrwwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer4053ljpdrwwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer4053ljpdrwwhTranslateResolveService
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

export class Modalcontainer4053ljpdrwwhLJPDRWWHRoutingModule {}
