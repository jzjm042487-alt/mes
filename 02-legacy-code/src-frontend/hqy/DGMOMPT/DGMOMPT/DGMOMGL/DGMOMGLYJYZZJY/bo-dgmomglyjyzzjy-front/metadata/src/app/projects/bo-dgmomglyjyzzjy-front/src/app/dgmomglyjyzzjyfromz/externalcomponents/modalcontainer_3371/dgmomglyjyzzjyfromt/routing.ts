
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer3371dgmomglyjyzzjyfromtTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer3371dgmomglyjyzzjyfromtRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer3371dgmomglyjyzzjyfromtRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer3371dgmomglyjyzzjyfromtTranslateResolveService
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

export class Modalcontainer3371dgmomglyjyzzjyfromtDGMOMGLYJYZZJYFromTRoutingModule {}
