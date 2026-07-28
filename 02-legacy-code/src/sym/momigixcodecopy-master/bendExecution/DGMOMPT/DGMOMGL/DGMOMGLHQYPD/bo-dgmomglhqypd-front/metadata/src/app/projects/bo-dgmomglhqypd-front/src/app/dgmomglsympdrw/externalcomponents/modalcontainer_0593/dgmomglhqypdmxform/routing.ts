
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer0593dgmomglhqypdmxformTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer0593dgmomglhqypdmxformRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer0593dgmomglhqypdmxformRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer0593dgmomglhqypdmxformTranslateResolveService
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

export class Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXFormRoutingModule {}
