
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer2433gcjmhqyjdglcardformTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer2433gcjmhqyjdglcardformRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer2433gcjmhqyjdglcardformRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer2433gcjmhqyjdglcardformTranslateResolveService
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

export class Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLCardFormRoutingModule {}
