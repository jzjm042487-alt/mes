
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GCJMHQYGSGLFormFrmControllerService as GCJMHQYGSGLFormFrmControllerService1 } from '../../services/gcjmhqygsglform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelconnectPages1'
})
export class rootviewmodelconnectPages1Handler extends CommandHandler {
    constructor(
        public _GCJMHQYGSGLFormFrmControllerService1: GCJMHQYGSGLFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('connectPages', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._GCJMHQYGSGLFormFrmControllerService1, 'connectPages', args, context);
        });

    }
}