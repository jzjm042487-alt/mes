
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer7138startbakingtimeTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer7138startbakingtimeRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer7138startbakingtimeRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer7138startbakingtimeTranslateResolveService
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

export class Modalcontainer7138startbakingtimeStartbakingTimeRoutingModule {}
