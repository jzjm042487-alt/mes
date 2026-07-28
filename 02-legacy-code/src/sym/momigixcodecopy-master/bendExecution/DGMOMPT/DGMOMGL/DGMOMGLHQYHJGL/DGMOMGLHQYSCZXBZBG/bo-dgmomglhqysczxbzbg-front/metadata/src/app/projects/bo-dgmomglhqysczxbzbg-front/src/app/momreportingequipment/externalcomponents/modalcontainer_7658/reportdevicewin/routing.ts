
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer7658reportdevicewinTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer7658reportdevicewinRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer7658reportdevicewinRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer7658reportdevicewinTranslateResolveService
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

export class Modalcontainer7658reportdevicewinReportDevicewinRoutingModule {}
