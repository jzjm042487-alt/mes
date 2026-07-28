
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer0638dgmomglhqyzpjtwhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer0638dgmomglhqyzpjtwhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer0638dgmomglhqyzpjtwhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer0638dgmomglhqyzpjtwhTranslateResolveService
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

export class Modalcontainer0638dgmomglhqyzpjtwhDGMOMGLHQYZPJTWHRoutingModule {}
