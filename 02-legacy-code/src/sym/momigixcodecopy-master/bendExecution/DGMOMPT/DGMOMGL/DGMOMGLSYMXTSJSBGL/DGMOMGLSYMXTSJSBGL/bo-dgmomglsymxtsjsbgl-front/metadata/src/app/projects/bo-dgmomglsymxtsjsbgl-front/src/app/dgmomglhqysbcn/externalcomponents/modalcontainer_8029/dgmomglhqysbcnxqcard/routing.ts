
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer8029dgmomglhqysbcnxqcardTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer8029dgmomglhqysbcnxqcardRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer8029dgmomglhqysbcnxqcardRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer8029dgmomglhqysbcnxqcardTranslateResolveService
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

export class Modalcontainer8029dgmomglhqysbcnxqcardDGMOMGLHQYSBCNXQCardRoutingModule {}
