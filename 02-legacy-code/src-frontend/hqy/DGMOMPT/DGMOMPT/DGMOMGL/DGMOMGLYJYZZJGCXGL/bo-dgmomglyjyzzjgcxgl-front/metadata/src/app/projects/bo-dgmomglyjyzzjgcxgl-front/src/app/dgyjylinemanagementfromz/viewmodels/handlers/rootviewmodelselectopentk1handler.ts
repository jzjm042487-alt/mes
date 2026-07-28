
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DgYjylineManagementFromZFrmControllerService as DgYjylineManagementFromZFrmControllerService1 } from '../../services/dgyjylinemanagementfromz_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelselectOpenTk1'
})
export class rootviewmodelselectOpenTk1Handler extends CommandHandler {
    constructor(
        public _DgYjylineManagementFromZFrmControllerService1: DgYjylineManagementFromZFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('selectOpenTk', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DgYjylineManagementFromZFrmControllerService1, 'selectOpenTk', args, context);
        });

    }
}