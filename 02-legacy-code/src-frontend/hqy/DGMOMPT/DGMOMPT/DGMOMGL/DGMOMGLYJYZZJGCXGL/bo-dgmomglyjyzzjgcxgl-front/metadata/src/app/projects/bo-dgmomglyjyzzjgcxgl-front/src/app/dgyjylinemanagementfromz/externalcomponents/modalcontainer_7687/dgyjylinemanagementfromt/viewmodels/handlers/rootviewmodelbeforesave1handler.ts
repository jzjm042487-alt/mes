
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DgYjylineManagementFromTFrmControllerService as DgYjylineManagementFromTFrmControllerService1 } from '../../services/dgyjylinemanagementfromt_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelbeforeSave1'
})
export class Modalcontainer7687dgyjylinemanagementfromtrootviewmodelbeforeSave1Handler extends CommandHandler {
    constructor(
        public _DgYjylineManagementFromTFrmControllerService1: DgYjylineManagementFromTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('beforeSave', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DgYjylineManagementFromTFrmControllerService1, 'beforeSave', args, context);
        });

    }
}