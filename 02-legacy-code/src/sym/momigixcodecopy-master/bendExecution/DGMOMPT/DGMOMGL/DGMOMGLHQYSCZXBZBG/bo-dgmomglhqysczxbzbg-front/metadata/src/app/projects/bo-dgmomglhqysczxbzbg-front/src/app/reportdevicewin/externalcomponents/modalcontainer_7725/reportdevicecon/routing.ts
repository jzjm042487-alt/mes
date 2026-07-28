
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer7725reportdeviceconTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer7725reportdeviceconRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer7725reportdeviceconRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer7725reportdeviceconTranslateResolveService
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

export class Modalcontainer7725reportdeviceconReportDeviceConRoutingModule {}
