
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DgYjylineManagementFromZFrmControllerService as DgYjylineManagementFromZFrmControllerService1 } from '../../services/dgyjylinemanagementfromz_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelzdyDeletDate1'
})
export class rootviewmodelzdyDeletDate1Handler extends CommandHandler {
    constructor(
        public _DgYjylineManagementFromZFrmControllerService1: DgYjylineManagementFromZFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('zdyDeletDate', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/selectid}'
                    ];
            return this.invoke(this._DgYjylineManagementFromZFrmControllerService1, 'zdyDeletDate', args, context);
        });

    }
}