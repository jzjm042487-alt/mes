
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLYKRWFrmControllerService as DGMOMGLYKRWFrmControllerService1 } from '../../services/dgmomglykrw_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmydel1'
})
export class rootviewmodelmydel1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLYKRWFrmControllerService1: DGMOMGLYKRWFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mydel', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLYKRWFrmControllerService1, 'mydel', args, context);
        });

    }
}