
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer3075dgmomglyjyzyzfromtTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer3075dgmomglyjyzyzfromtRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer3075dgmomglyjyzyzfromtRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer3075dgmomglyjyzyzfromtTranslateResolveService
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

export class Modalcontainer3075dgmomglyjyzyzfromtDGMOMGLYJYZYZFromTRoutingModule {}
