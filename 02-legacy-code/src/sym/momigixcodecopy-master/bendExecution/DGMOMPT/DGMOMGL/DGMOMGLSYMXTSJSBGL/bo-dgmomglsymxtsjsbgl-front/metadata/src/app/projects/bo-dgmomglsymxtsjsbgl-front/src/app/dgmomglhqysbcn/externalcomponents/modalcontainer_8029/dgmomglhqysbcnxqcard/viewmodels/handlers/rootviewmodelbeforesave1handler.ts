
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYSBCNXQCardFrmControllerService as DGMOMGLHQYSBCNXQCardFrmControllerService1 } from '../../services/dgmomglhqysbcnxqcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelbeforeSave1'
})
export class Modalcontainer8029dgmomglhqysbcnxqcardrootviewmodelbeforeSave1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYSBCNXQCardFrmControllerService1: DGMOMGLHQYSBCNXQCardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('beforeSave', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYSBCNXQCardFrmControllerService1, 'beforeSave', args, context);
        });

    }
}