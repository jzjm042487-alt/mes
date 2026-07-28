
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { RclgxtqqlistFrmControllerService as RclgxtqqlistFrmControllerService1 } from '../../services/rclgxtqqlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelopenEdit1'
})
export class rootviewmodelopenEdit1Handler extends CommandHandler {
    constructor(
        public _RclgxtqqlistFrmControllerService1: RclgxtqqlistFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('openEdit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/methods}'
                    ];
            return this.invoke(this._RclgxtqqlistFrmControllerService1, 'openEdit', args, context);
        });

    }
}