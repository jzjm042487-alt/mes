
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer7178dgmomglsymxtsjsblxwhformRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer7178dgmomglsymxtsjsblxwhformTranslateResolveService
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

export class Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXWHFormRoutingModule {}
