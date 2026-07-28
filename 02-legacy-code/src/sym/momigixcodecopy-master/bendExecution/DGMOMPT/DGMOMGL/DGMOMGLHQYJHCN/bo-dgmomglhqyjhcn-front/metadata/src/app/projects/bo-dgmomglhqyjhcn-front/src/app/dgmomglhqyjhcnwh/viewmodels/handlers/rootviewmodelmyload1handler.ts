
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYJHCNWHFrmControllerService as DGMOMGLHQYJHCNWHFrmControllerService1 } from '../../services/dgmomglhqyjhcnwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload1'
})
export class rootviewmodelmyload1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYJHCNWHFrmControllerService1: DGMOMGLHQYJHCNWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYJHCNWHFrmControllerService1, 'myload', args, context);
        });

    }
}