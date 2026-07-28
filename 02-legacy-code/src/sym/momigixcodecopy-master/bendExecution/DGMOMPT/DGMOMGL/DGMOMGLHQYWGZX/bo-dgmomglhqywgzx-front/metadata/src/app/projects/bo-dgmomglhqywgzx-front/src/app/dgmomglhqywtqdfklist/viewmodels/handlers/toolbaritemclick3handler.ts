
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYWTQDFKListFrmControllerService as DGMOMGLHQYWTQDFKListFrmControllerService1 } from '../../services/dgmomglhqywtqdfklist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick3'
})
export class toolBarItemClick3Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYWTQDFKListFrmControllerService1: DGMOMGLHQYWTQDFKListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick3', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYWTQDFKListFrmControllerService1, 'toolBarItemClick3', args, context);
        });

    }
}