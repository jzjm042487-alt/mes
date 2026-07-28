
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMQUALITYDATAXCFZFrmControllerService as DGMOMQUALITYDATAXCFZFrmControllerService1 } from '../../services/dgmomqualitydataxcfz_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridcomponentviewmodelEnableDeactivateClick2'
})
export class datagridcomponentviewmodelEnableDeactivateClick2Handler extends CommandHandler {
    constructor(
        public _DGMOMQUALITYDATAXCFZFrmControllerService1: DGMOMQUALITYDATAXCFZFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('EnableDeactivateClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ids}', 
                '{COMMAND~/params/flag}'
                    ];
            return this.invoke(this._DGMOMQUALITYDATAXCFZFrmControllerService1, 'EnableDeactivateClick', args, context);
        });

    }
}