
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Externalcontainer4890aboutuserslistTranslateResolveService } from './lang/lang-pipe';
import { Externalcontainer4890aboutuserslistRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Externalcontainer4890aboutuserslistRootComponent,
        children: [
        ],
        resolve: {
            'translate': Externalcontainer4890aboutuserslistTranslateResolveService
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

export class Externalcontainer4890aboutuserslistAboutUsersListRoutingModule {}
