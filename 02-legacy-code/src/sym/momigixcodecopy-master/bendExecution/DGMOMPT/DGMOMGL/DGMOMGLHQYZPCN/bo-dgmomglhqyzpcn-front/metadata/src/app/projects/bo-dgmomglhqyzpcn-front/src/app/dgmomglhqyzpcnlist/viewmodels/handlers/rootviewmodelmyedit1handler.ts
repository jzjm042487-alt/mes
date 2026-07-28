
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYZPCNListFrmControllerService as DGMOMGLHQYZPCNListFrmControllerService1 } from '../../services/dgmomglhqyzpcnlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyedit1'
})
export class rootviewmodelmyedit1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYZPCNListFrmControllerService1: DGMOMGLHQYZPCNListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myedit', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYZPCNListFrmControllerService1, 'myedit', args, context);
        });

    }
}