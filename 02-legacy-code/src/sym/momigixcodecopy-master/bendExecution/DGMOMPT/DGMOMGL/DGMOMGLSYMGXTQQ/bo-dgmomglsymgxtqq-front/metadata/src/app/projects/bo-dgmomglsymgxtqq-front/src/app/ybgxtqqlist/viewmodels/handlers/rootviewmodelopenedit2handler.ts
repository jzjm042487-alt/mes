
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { YbgxtqqlistFrmControllerService as YbgxtqqlistFrmControllerService1 } from '../../services/ybgxtqqlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelopenEdit2'
})
export class rootviewmodelopenEdit2Handler extends CommandHandler {
    constructor(
        public _YbgxtqqlistFrmControllerService1: YbgxtqqlistFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('openEdit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/methods}'
                    ];
            return this.invoke(this._YbgxtqqlistFrmControllerService1, 'openEdit', args, context);
        });

    }
}