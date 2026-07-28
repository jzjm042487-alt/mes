
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYJHCNListFrmControllerService as DGMOMGLHQYJHCNListFrmControllerService1 } from '../../services/dgmomglhqyjhcnlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmydel1'
})
export class rootviewmodelmydel1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYJHCNListFrmControllerService1: DGMOMGLHQYJHCNListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mydel', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYJHCNListFrmControllerService1, 'mydel', args, context);
        });

    }
}