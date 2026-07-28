
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer1118endbakintimeTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer1118endbakintimeRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer1118endbakintimeRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer1118endbakintimeTranslateResolveService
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

export class Modalcontainer1118endbakintimeEndbakinTimeRoutingModule {}
