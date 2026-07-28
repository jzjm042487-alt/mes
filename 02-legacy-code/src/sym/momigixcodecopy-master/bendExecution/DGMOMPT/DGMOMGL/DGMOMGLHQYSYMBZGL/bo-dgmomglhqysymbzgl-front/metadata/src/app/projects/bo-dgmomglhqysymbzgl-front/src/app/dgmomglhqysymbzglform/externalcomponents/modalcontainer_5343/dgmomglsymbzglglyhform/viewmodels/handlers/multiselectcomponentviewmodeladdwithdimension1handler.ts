
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { NavigationMiddlewareService as NavigationMiddlewareService1 } from '@farris/command-services';
import { NavigationService as NavigationService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'multiselectcomponentviewmodelAddWithDimension1'
})
export class Modalcontainer5343dgmomglsymbzglglyhformmultiselectcomponentviewmodelAddWithDimension1Handler extends CommandHandler {
    constructor(
        public _NavigationMiddlewareService1: NavigationMiddlewareService1,
        public _NavigationService1: NavigationService1
    ) {
        super();
    }

    schedule() {
        this.addTask('getTabId', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/params}', 
                ''
                    ];
            return this.invoke(this._NavigationMiddlewareService1, 'getTabId', args, context);
        });

        this.addTask('openMenuWithDimension', (context: CommandContext) => {
            const args = [
                '{COMMAND~/results/getTabId}', 
                '{COMMAND~/params/funcId}', 
                '{COMMAND~/params/params}', 
                '{COMMAND~/params/enableRefresh}', 
                '{COMMAND~/params/dim1}', 
                '{COMMAND~/params/dim2}', 
                '{COMMAND~/params/tabName}', 
                '{COMMAND~/params/metadataId}', 
                '{COMMAND~/params/destructuring}'
                    ];
            return this.invoke(this._NavigationService1, 'openMenuWithDimension', args, context);
        });

        this.addLink('getTabId', 'openMenuWithDimension', `1==1`);
    }
}