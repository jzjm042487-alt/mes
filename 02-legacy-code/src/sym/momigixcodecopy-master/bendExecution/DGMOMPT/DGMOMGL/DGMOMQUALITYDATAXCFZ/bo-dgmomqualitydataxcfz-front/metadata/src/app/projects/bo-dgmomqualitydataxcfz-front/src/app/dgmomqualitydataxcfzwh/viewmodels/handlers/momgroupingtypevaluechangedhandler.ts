
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMQUALITYDATAXCFZWHFrmControllerService as DGMOMQUALITYDATAXCFZWHFrmControllerService1 } from '../../services/dgmomqualitydataxcfzwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momGroupingTypeValueChanged'
})
export class momGroupingTypeValueChangedHandler extends CommandHandler {
    constructor(
        public _DGMOMQUALITYDATAXCFZWHFrmControllerService1: DGMOMQUALITYDATAXCFZWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momGroupingTypeValueChanged', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMQUALITYDATAXCFZWHFrmControllerService1, 'momGroupingTypeValueChanged', args, context);
        });

    }
}