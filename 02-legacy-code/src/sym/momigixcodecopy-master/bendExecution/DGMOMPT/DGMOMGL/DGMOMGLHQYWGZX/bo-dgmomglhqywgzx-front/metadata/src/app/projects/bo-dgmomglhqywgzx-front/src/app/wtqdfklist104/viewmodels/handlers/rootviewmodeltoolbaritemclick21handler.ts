
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { WTQDFKList104FrmControllerService as WTQDFKList104FrmControllerService1 } from '../../services/wtqdfklist104_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick21'
})
export class rootviewmodeltoolBarItemClick21Handler extends CommandHandler {
    constructor(
        public _WTQDFKList104FrmControllerService1: WTQDFKList104FrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._WTQDFKList104FrmControllerService1, 'toolBarItemClick2', args, context);
        });

    }
}