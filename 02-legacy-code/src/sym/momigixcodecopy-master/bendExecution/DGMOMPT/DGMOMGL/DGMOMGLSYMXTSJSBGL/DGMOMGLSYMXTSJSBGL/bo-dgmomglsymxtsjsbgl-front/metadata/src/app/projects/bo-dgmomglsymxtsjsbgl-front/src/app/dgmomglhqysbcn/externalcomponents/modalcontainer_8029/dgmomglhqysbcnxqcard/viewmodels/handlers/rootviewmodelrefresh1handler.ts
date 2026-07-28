
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ListDataService as ListDataService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelrefresh1'
})
export class Modalcontainer8029dgmomglhqysbcnxqcardrootviewmodelrefresh1Handler extends CommandHandler {
    constructor(
        public _ListDataService1: ListDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('refresh', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/commandName}', 
                '{COMMAND~/params/frameId}'
                    ];
            return this.invoke(this._ListDataService1, 'refresh', args, context);
        });

    }
}