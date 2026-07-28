
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Externalcontainer2057dgmomglsymkcmxTranslateResolveService } from './lang/lang-pipe';
import { Externalcontainer2057dgmomglsymkcmxRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Externalcontainer2057dgmomglsymkcmxRootComponent,
        children: [
        ],
        resolve: {
            'translate': Externalcontainer2057dgmomglsymkcmxTranslateResolveService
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

export class Externalcontainer2057dgmomglsymkcmxDGMOMGLSYMKCMXRoutingModule {}
