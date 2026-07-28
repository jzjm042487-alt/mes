
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYBZXZGLListFrmControllerService as DGMOMGLHQYBZXZGLListFrmControllerService1 } from '../../services/dgmomglhqybzxzgllist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick3'
})
export class toolBarItemClick3Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYBZXZGLListFrmControllerService1: DGMOMGLHQYBZXZGLListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick3', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainId}', 
                '{COMMAND~/params/teamId}'
                    ];
            return this.invoke(this._DGMOMGLHQYBZXZGLListFrmControllerService1, 'toolBarItemClick3', args, context);
        });

    }
}