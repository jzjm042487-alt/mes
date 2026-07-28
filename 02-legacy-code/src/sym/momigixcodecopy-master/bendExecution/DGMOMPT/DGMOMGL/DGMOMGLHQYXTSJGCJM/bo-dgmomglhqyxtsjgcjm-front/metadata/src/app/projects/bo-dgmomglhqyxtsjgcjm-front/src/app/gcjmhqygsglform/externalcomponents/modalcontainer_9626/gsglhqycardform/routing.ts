
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer9626gsglhqycardformTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer9626gsglhqycardformRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer9626gsglhqycardformRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer9626gsglhqycardformTranslateResolveService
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

export class Modalcontainer9626gsglhqycardformGSGLHqyCardFormRoutingModule {}
