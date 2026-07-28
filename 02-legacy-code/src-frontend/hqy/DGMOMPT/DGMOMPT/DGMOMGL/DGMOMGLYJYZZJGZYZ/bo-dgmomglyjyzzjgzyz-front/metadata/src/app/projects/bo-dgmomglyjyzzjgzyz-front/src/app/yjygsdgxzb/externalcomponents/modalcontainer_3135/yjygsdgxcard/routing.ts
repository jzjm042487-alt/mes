
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer3135yjygsdgxcardTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer3135yjygsdgxcardRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer3135yjygsdgxcardRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer3135yjygsdgxcardTranslateResolveService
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

export class Modalcontainer3135yjygsdgxcardyjygsdgxcardRoutingModule {}
