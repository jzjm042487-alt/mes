
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer3991workprocessmaincardTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer3991workprocessmaincardRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer3991workprocessmaincardRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer3991workprocessmaincardTranslateResolveService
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

export class Modalcontainer3991workprocessmaincardWorkProcessmainCardRoutingModule {}
