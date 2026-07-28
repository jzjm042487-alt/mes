
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer8636dgmomglhqypbjhwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer8636dgmomglhqypbjhwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer8636dgmomglhqypbjhwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer8636dgmomglhqypbjhwhTranslateResolveService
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

export class Modalcontainer8636dgmomglhqypbjhwhDGMOMGLHqyPBJHWHRoutingModule {}
