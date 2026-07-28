
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer1469dgmomglhqywgjtcardTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer1469dgmomglhqywgjtcardRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer1469dgmomglhqywgjtcardRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer1469dgmomglhqywgjtcardTranslateResolveService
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

export class Modalcontainer1469dgmomglhqywgjtcardDGMOMGLHQYWGJTCardRoutingModule {}
