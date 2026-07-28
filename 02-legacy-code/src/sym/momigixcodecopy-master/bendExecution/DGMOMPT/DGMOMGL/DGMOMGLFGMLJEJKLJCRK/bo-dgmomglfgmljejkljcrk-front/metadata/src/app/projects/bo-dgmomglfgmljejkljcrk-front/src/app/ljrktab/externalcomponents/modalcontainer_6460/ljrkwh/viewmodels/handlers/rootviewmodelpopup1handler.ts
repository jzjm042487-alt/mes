
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { NavigationMiddlewareService as NavigationMiddlewareService1 } from '@farris/command-services';
import { NavigationService as NavigationService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelPopUp1'
})
export class Modalcontainer6460ljrkwhrootviewmodelPopUp1Handler extends CommandHandler {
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

        this.addTask('open', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mode}', 
                '{COMMAND~/params/modalId}', 
                '{COMMAND~/params/url}', 
                '{COMMAND~/params/configs}', 
                '{COMMAND~/results/getTabId}', 
                '{COMMAND~/params/tabType}', 
                '{COMMAND~/params/funcOrAppId}', 
                '{COMMAND~/params/appEntrance}', 
                '{COMMAND~/params/params}', 
                '{COMMAND~/params/tabName}', 
                '{COMMAND~/params/enableRefresh}', 
                '{COMMAND~/params/destructuring}'
                    ];
            return this.invoke(this._NavigationService1, 'open', args, context);
        });

        this.addLink('getTabId', 'open', `1==1`);
    }
}