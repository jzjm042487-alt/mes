
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer2776dgmomglsympdwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer2776dgmomglsympdwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer2776dgmomglsympdwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer2776dgmomglsympdwhTranslateResolveService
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

export class Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDWHRoutingModule {}
