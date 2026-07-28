
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer8082dgyjyheatdevicefromtRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer8082dgyjyheatdevicefromtRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService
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

export class Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTRoutingModule {}
