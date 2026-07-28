
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PDZXListFrmControllerService as PDZXListFrmControllerService1 } from '../../services/pdzxlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridEndinventory1'
})
export class datagridEndinventory1Handler extends CommandHandler {
    constructor(
        public _PDZXListFrmControllerService1: PDZXListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('endinventory', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainId}', 
                '{COMMAND~/params/momInventoryState}'
                    ];
            return this.invoke(this._PDZXListFrmControllerService1, 'endinventory', args, context);
        });

    }
}