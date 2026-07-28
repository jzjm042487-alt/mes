
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYBZXZGLListFrmControllerService as DGMOMGLHQYBZXZGLListFrmControllerService1 } from '../../services/dgmomglhqybzxzgllist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick4'
})
export class toolBarItemClick4Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYBZXZGLListFrmControllerService1: DGMOMGLHQYBZXZGLListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick4', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYBZXZGLListFrmControllerService1, 'toolBarItemClick4', args, context);
        });

    }
}