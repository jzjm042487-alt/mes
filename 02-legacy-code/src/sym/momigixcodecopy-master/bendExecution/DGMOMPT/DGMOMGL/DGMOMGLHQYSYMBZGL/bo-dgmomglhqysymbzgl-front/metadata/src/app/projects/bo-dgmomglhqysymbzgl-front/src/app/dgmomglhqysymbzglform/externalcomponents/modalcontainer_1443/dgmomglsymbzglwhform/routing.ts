
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer1443dgmomglsymbzglwhformTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer1443dgmomglsymbzglwhformRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer1443dgmomglsymbzglwhformRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer1443dgmomglsymbzglwhformTranslateResolveService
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

export class Modalcontainer1443dgmomglsymbzglwhformDGMOMGLSYMBZGLWHFormRoutingModule {}
