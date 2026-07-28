
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { JCGXTTQLBFrmControllerService as JCGXTTQLBFrmControllerService1 } from '../../services/jcgxttqlb_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelopenEdit1'
})
export class rootviewmodelopenEdit1Handler extends CommandHandler {
    constructor(
        public _JCGXTTQLBFrmControllerService1: JCGXTTQLBFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('openEdit', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._JCGXTTQLBFrmControllerService1, 'openEdit', args, context);
        });

    }
}