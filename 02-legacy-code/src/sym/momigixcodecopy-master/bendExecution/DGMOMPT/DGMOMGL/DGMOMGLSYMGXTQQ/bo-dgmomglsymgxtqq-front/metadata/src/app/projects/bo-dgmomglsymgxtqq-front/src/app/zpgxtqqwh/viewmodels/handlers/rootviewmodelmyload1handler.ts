
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ZPGXTQQWHFrmControllerService as ZPGXTQQWHFrmControllerService1 } from '../../services/zpgxtqqwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload1'
})
export class rootviewmodelmyload1Handler extends CommandHandler {
    constructor(
        public _ZPGXTQQWHFrmControllerService1: ZPGXTQQWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._ZPGXTQQWHFrmControllerService1, 'myload', args, context);
        });

    }
}