
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PDZXMXWHFrmControllerService as PDZXMXWHFrmControllerService1 } from '../../services/pdzxmxwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momInventoryNumberFieldValueChanged'
})
export class Modalcontainer9279pdzxmxwhmomInventoryNumberFieldValueChangedHandler extends CommandHandler {
    constructor(
        public _PDZXMXWHFrmControllerService1: PDZXMXWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momInventoryNumberFieldValueChanged', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._PDZXMXWHFrmControllerService1, 'momInventoryNumberFieldValueChanged', args, context);
        });

    }
}