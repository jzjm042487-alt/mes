
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer5178dgmomglhqyhbjhmbTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer5178dgmomglhqyhbjhmbRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer5178dgmomglhqyhbjhmbRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer5178dgmomglhqyhbjhmbTranslateResolveService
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

export class Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBRoutingModule {}
