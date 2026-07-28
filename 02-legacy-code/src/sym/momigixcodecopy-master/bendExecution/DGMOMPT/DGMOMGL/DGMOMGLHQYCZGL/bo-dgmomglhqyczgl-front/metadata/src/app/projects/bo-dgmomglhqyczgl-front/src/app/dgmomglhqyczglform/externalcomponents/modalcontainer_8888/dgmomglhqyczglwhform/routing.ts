
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer8888dgmomglhqyczglwhformTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer8888dgmomglhqyczglwhformRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer8888dgmomglhqyczglwhformRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer8888dgmomglhqyczglwhformTranslateResolveService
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

export class Modalcontainer8888dgmomglhqyczglwhformDGMOMGLHQYCZGLWHFormRoutingModule {}
