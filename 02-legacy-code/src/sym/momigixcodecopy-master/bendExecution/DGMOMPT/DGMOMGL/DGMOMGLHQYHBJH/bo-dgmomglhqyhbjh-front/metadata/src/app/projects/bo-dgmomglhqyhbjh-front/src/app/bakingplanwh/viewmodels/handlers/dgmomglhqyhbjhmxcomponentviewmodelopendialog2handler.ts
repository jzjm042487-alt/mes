
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DialogService as DialogService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'dgmomglhqyhbjhmxcomponentviewmodelopenDialog2'
})
export class dgmomglhqyhbjhmxcomponentviewmodelopenDialog2Handler extends CommandHandler {
    constructor(
        public _DialogService1: DialogService1
    ) {
        super();
    }

    schedule() {
        this.addTask('openModal', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/config}', 
                '{COMMAND~/params/modalId}', 
                '{COMMAND~/params/params}'
                    ];
            return this.invoke(this._DialogService1, 'openModal', args, context);
        });

    }
}