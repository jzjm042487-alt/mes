
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer1009dgmomhqybcglwhformTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer1009dgmomhqybcglwhformRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer1009dgmomhqybcglwhformRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer1009dgmomhqybcglwhformTranslateResolveService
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

export class Modalcontainer1009dgmomhqybcglwhformDGMOMHQYBCGLWHFormRoutingModule {}
