
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer5343dgmomglsymbzglglyhformTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer5343dgmomglsymbzglglyhformRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer5343dgmomglsymbzglglyhformRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer5343dgmomglsymbzglglyhformTranslateResolveService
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

export class Modalcontainer5343dgmomglsymbzglglyhformDGMOMGLSYMBZGLGLYHFormRoutingModule {}
