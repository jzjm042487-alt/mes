
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer4046zzpconfigcardTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer4046zzpconfigcardRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer4046zzpconfigcardRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer4046zzpconfigcardTranslateResolveService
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

export class Modalcontainer4046zzpconfigcardZZPConfigcardRoutingModule {}
