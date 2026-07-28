
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer4546dgmomglhqyhbjhmblistTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer4546dgmomglhqyhbjhmblistRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer4546dgmomglhqyhbjhmblistRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer4546dgmomglhqyhbjhmblistTranslateResolveService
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

export class Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBListRoutingModule {}
