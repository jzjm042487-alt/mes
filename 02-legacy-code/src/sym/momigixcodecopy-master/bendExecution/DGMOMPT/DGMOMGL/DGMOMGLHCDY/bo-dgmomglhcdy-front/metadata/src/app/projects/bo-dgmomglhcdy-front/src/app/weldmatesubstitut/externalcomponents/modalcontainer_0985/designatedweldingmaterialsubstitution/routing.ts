
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer0985designatedweldingmaterialsubstitutionTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer0985designatedweldingmaterialsubstitutionRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer0985designatedweldingmaterialsubstitutionRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer0985designatedweldingmaterialsubstitutionTranslateResolveService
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

export class Modalcontainer0985designatedweldingmaterialsubstitutionDesignatedWeldingMaterialSubstitutionRoutingModule {}
