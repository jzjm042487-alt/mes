
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer6733dgmomglsymhjglwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer6733dgmomglsymhjglwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer6733dgmomglsymhjglwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer6733dgmomglsymhjglwhTranslateResolveService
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

export class Modalcontainer6733dgmomglsymhjglwhDGMOMGLSYMHJGLWHRoutingModule {}
