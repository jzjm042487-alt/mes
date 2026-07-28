
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer1817gcjmsymqyglwhformTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer1817gcjmsymqyglwhformRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer1817gcjmsymqyglwhformRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer1817gcjmsymqyglwhformTranslateResolveService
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

export class Modalcontainer1817gcjmsymqyglwhformGCJMSYMQYGLWHFormRoutingModule {}
