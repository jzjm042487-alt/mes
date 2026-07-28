
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMQUALITYDATAXCFZFrmControllerService as DGMOMQUALITYDATAXCFZFrmControllerService1 } from '../../services/dgmomqualitydataxcfz_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelselectOpenTk1'
})
export class rootviewmodelselectOpenTk1Handler extends CommandHandler {
    constructor(
        public _DGMOMQUALITYDATAXCFZFrmControllerService1: DGMOMQUALITYDATAXCFZFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('selectOpenTk', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}'
                    ];
            return this.invoke(this._DGMOMQUALITYDATAXCFZFrmControllerService1, 'selectOpenTk', args, context);
        });

    }
}