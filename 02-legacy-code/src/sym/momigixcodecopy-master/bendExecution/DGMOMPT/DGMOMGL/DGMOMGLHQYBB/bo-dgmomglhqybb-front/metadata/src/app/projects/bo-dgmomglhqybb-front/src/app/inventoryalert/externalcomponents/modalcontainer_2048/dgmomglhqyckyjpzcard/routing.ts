
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer2048dgmomglhqyckyjpzcardTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer2048dgmomglhqyckyjpzcardRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer2048dgmomglhqyckyjpzcardRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer2048dgmomglhqyckyjpzcardTranslateResolveService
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

export class Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYCKYJPZCardRoutingModule {}
