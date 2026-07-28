
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer1923dgmomglykrwcardTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer1923dgmomglykrwcardRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer1923dgmomglykrwcardRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer1923dgmomglykrwcardTranslateResolveService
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

export class Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWCardRoutingModule {}
