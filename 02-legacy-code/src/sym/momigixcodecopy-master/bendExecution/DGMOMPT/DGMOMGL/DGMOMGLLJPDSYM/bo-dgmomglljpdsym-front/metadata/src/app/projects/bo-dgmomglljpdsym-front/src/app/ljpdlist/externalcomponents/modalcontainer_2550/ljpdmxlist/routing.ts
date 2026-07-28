
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer2550ljpdmxlistTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer2550ljpdmxlistRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer2550ljpdmxlistRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer2550ljpdmxlistTranslateResolveService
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

export class Modalcontainer2550ljpdmxlistLJPDMXListRoutingModule {}
