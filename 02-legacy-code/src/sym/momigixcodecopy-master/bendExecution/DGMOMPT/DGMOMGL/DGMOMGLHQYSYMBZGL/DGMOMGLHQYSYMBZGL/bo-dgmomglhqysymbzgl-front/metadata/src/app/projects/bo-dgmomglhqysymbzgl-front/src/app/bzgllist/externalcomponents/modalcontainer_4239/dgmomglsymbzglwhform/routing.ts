
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer4239dgmomglsymbzglwhformTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer4239dgmomglsymbzglwhformRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer4239dgmomglsymbzglwhformRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer4239dgmomglsymbzglwhformTranslateResolveService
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

export class Modalcontainer4239dgmomglsymbzglwhformDGMOMGLSYMBZGLWHFormRoutingModule {}
