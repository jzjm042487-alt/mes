
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ReturnstoreFrmControllerService as ReturnstoreFrmControllerService1 } from '../../services/returnstore_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridcomponentviewmodelisEdit1'
})
export class datagridcomponentviewmodelisEdit1Handler extends CommandHandler {
    constructor(
        public _ReturnstoreFrmControllerService1: ReturnstoreFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('isEdit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/state}'
                    ];
            return this.invoke(this._ReturnstoreFrmControllerService1, 'isEdit', args, context);
        });

    }
}