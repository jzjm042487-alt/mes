
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYCZGLFormFrmControllerService as DGMOMGLHQYCZGLFormFrmControllerService1 } from '../../services/dgmomglhqyczglform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelselectOpenTk1'
})
export class rootviewmodelselectOpenTk1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYCZGLFormFrmControllerService1: DGMOMGLHQYCZGLFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('selectOpenTk', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DGMOMGLHQYCZGLFormFrmControllerService1, 'selectOpenTk', args, context);
        });

    }
}