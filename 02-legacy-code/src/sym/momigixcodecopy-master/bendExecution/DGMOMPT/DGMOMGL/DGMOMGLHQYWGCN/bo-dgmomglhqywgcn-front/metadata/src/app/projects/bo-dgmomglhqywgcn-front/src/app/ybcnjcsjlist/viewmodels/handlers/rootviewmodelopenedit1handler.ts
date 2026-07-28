
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { YbcnjcsjlistFrmControllerService as YbcnjcsjlistFrmControllerService1 } from '../../services/ybcnjcsjlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelopenEdit1'
})
export class rootviewmodelopenEdit1Handler extends CommandHandler {
    constructor(
        public _YbcnjcsjlistFrmControllerService1: YbcnjcsjlistFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('openEdit', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._YbcnjcsjlistFrmControllerService1, 'openEdit', args, context);
        });

    }
}