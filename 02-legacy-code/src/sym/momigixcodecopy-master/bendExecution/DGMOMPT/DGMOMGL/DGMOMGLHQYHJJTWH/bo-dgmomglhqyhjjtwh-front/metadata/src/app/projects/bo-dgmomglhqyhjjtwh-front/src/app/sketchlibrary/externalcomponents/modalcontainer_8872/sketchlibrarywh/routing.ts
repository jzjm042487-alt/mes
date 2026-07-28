
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Modalcontainer8872sketchlibrarywhTranslateResolveService } from './lang/lang-pipe';
import { Modalcontainer8872sketchlibrarywhRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Modalcontainer8872sketchlibrarywhRootComponent,
        children: [
        ],
        resolve: {
            'translate': Modalcontainer8872sketchlibrarywhTranslateResolveService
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

export class Modalcontainer8872sketchlibrarywhSketchLibraryWHRoutingModule {}
