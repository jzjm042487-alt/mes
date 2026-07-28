
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYBZXZGLListFrmControllerService as DGMOMGLHQYBZXZGLListFrmControllerService1 } from '../../services/dgmomglhqybzxzgllist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'userinfoLookupPicking2'
})
export class userinfoLookupPicking2Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYBZXZGLListFrmControllerService1: DGMOMGLHQYBZXZGLListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('userinfoLookupPicking2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYBZXZGLListFrmControllerService1, 'userinfoLookupPicking2', args, context);
        });

    }
}