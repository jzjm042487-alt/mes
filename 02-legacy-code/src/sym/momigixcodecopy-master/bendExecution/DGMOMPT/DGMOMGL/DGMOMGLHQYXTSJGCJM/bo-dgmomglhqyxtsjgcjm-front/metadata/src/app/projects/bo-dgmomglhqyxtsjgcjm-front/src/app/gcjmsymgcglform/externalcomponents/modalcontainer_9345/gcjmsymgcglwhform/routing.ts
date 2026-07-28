
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer9345gcjmsymgcglwhformTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer9345gcjmsymgcglwhformRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer9345gcjmsymgcglwhformRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer9345gcjmsymgcglwhformTranslateResolveService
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

export class Modalcontainer9345gcjmsymgcglwhformGCJMSYMGCGLWHFormRoutingModule {}
