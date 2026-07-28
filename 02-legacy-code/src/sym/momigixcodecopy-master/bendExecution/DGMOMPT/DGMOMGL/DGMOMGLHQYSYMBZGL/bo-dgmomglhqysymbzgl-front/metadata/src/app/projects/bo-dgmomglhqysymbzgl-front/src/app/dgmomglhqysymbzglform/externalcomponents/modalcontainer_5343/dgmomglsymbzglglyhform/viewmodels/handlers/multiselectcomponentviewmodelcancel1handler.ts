
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DialogService as DialogService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'multiselectcomponentviewmodelcancel1'
})
export class Modalcontainer5343dgmomglsymbzglglyhformmultiselectcomponentviewmodelcancel1Handler extends CommandHandler {
    constructor(
        public _DialogService1: DialogService1
    ) {
        super();
    }

    schedule() {
        this.addTask('cancel', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DialogService1, 'cancel', args, context);
        });

    }
}