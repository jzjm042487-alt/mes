
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLYJYZZJYFromZFrmControllerService as DGMOMGLYJYZZJYFromZFrmControllerService1 } from '../../services/dgmomglyjyzzjyfromz_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelselectOpenTk1'
})
export class rootviewmodelselectOpenTk1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLYJYZZJYFromZFrmControllerService1: DGMOMGLYJYZZJYFromZFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('selectOpenTk', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DGMOMGLYJYZZJYFromZFrmControllerService1, 'selectOpenTk', args, context);
        });

    }
}