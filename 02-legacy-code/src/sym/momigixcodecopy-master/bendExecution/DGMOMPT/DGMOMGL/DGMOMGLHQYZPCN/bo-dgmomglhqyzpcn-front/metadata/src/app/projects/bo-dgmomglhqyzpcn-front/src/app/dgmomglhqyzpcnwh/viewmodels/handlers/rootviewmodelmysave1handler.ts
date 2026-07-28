
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYZPCNWHFrmControllerService as DGMOMGLHQYZPCNWHFrmControllerService1 } from '../../services/dgmomglhqyzpcnwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class rootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYZPCNWHFrmControllerService1: DGMOMGLHQYZPCNWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYZPCNWHFrmControllerService1, 'mysave', args, context);
        });

    }
}