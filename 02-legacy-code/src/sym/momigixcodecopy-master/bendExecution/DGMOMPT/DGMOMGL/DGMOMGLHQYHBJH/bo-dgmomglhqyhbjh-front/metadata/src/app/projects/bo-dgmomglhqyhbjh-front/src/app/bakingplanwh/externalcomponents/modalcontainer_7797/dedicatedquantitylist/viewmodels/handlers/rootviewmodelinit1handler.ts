
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DedicatedQuantityListFrmControllerService as DedicatedQuantityListFrmControllerService1 } from '../../services/dedicatedquantitylist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelinit1'
})
export class Modalcontainer7797dedicatedquantitylistrootviewmodelinit1Handler extends CommandHandler {
    constructor(
        public _DedicatedQuantityListFrmControllerService1: DedicatedQuantityListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('init', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DedicatedQuantityListFrmControllerService1, 'init', args, context);
        });

    }
}