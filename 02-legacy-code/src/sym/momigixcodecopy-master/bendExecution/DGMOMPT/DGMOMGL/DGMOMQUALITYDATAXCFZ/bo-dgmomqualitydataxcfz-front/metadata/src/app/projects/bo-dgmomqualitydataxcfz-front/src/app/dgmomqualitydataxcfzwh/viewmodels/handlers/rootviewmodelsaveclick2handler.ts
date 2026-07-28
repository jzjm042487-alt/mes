
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMQUALITYDATAXCFZWHFrmControllerService as DGMOMQUALITYDATAXCFZWHFrmControllerService1 } from '../../services/dgmomqualitydataxcfzwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelsaveClick2'
})
export class rootviewmodelsaveClick2Handler extends CommandHandler {
    constructor(
        public _DGMOMQUALITYDATAXCFZWHFrmControllerService1: DGMOMQUALITYDATAXCFZWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('saveClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/momGroupingType}'
                    ];
            return this.invoke(this._DGMOMQUALITYDATAXCFZWHFrmControllerService1, 'saveClick', args, context);
        });

    }
}