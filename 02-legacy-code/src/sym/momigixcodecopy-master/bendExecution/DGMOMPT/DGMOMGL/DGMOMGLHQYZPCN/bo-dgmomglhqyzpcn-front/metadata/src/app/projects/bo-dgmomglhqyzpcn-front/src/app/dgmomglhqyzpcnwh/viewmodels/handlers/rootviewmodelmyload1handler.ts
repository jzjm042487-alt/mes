
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYZPCNWHFrmControllerService as DGMOMGLHQYZPCNWHFrmControllerService1 } from '../../services/dgmomglhqyzpcnwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload1'
})
export class rootviewmodelmyload1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYZPCNWHFrmControllerService1: DGMOMGLHQYZPCNWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYZPCNWHFrmControllerService1, 'myload', args, context);
        });

    }
}