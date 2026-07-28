
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYBLCNWHFrmControllerService as DGMOMGLHQYBLCNWHFrmControllerService1 } from '../../services/dgmomglhqyblcnwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyedel1'
})
export class rootviewmodelmyedel1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYBLCNWHFrmControllerService1: DGMOMGLHQYBLCNWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myedel', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYBLCNWHFrmControllerService1, 'myedel', args, context);
        });

    }
}