
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYBZXZGLListFrmControllerService as DGMOMGLHQYBZXZGLListFrmControllerService1 } from '../../services/dgmomglhqybzxzgllist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class rootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYBZXZGLListFrmControllerService1: DGMOMGLHQYBZXZGLListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYBZXZGLListFrmControllerService1, 'mysave', args, context);
        });

    }
}