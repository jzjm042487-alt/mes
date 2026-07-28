
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer2807tqckwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer2807tqckwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer2807tqckwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer2807tqckwhTranslateResolveService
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

export class Modalcontainer2807tqckwhTQCKWHRoutingModule {}
