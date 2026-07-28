
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PDZXMXWHFrmControllerService as PDZXMXWHFrmControllerService1 } from '../../services/pdzxmxwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelinitload1'
})
export class Modalcontainer9279pdzxmxwhrootviewmodelinitload1Handler extends CommandHandler {
    constructor(
        public _PDZXMXWHFrmControllerService1: PDZXMXWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('initload', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._PDZXMXWHFrmControllerService1, 'initload', args, context);
        });

    }
}