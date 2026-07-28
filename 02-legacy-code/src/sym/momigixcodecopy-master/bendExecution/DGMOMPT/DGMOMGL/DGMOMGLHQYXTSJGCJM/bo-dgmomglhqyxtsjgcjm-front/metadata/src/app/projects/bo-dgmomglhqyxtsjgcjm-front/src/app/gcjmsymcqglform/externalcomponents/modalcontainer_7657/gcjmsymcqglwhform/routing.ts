
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer7657gcjmsymcqglwhformTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer7657gcjmsymcqglwhformRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer7657gcjmsymcqglwhformRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer7657gcjmsymcqglwhformTranslateResolveService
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

export class Modalcontainer7657gcjmsymcqglwhformGCJMSYMCQGLWHFormRoutingModule {}
