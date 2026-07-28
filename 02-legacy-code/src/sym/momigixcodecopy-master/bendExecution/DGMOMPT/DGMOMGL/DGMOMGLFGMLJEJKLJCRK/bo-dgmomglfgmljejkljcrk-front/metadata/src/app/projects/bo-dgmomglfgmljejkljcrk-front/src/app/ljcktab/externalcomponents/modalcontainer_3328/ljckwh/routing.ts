
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer3328ljckwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer3328ljckwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer3328ljckwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer3328ljckwhTranslateResolveService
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

export class Modalcontainer3328ljckwhLJCKWHRoutingModule {}
