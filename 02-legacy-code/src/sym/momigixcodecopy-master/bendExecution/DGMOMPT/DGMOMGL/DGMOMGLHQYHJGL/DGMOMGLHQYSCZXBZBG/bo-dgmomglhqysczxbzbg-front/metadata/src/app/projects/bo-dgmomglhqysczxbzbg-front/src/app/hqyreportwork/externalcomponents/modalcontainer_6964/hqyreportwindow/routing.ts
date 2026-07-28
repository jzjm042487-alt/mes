
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer6964hqyreportwindowTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer6964hqyreportwindowRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer6964hqyreportwindowRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer6964hqyreportwindowTranslateResolveService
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

export class Modalcontainer6964hqyreportwindowHqyReportWindowRoutingModule {}
