
import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { Externalcontainer6689inventoryinquiryTranslateResolveService } from './lang/lang-pipe';
import { Externalcontainer6689inventoryinquiryRootComponent } from './components/root-component/rootcomponent';

const routes: Routes = [
    {
        path: '',
        component: Externalcontainer6689inventoryinquiryRootComponent,
        children: [
        ],
        resolve: {
            'translate': Externalcontainer6689inventoryinquiryTranslateResolveService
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

export class Externalcontainer6689inventoryinquiryInventoryInquiryRoutingModule {}
