
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLYJYZYZFromZFrmControllerService as DGMOMGLYJYZYZFromZFrmControllerService1 } from '../../services/dgmomglyjyzyzfromz_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelselectOpenTk1'
})
export class rootviewmodelselectOpenTk1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLYJYZYZFromZFrmControllerService1: DGMOMGLYJYZYZFromZFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('selectOpenTk', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DGMOMGLYJYZYZFromZFrmControllerService1, 'selectOpenTk', args, context);
        });

    }
}