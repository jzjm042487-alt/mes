
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer6481userconnectcardTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer6481userconnectcardRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer6481userconnectcardRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer6481userconnectcardTranslateResolveService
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

export class Modalcontainer6481userconnectcarduserConnectCardRoutingModule {}
