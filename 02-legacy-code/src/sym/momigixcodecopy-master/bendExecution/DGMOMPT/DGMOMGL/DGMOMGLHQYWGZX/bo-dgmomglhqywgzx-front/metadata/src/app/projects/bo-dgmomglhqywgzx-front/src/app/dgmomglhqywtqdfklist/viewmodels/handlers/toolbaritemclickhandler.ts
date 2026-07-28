
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYWTQDFKListFrmControllerService as DGMOMGLHQYWTQDFKListFrmControllerService1 } from '../../services/dgmomglhqywtqdfklist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class toolBarItemClickHandler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYWTQDFKListFrmControllerService1: DGMOMGLHQYWTQDFKListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYWTQDFKListFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}