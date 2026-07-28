
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ListDataService as ListDataService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rightdatagridcomponentviewmodelLoadNavList1'
})
export class rightdatagridcomponentviewmodelLoadNavList1Handler extends CommandHandler {
    constructor(
        public _ListDataService1: ListDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('load', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/filter}', 
                '{COMMAND~/params/sort}'
                    ];
            return this.invoke(this._ListDataService1, 'load', args, context);
        });

    }
}