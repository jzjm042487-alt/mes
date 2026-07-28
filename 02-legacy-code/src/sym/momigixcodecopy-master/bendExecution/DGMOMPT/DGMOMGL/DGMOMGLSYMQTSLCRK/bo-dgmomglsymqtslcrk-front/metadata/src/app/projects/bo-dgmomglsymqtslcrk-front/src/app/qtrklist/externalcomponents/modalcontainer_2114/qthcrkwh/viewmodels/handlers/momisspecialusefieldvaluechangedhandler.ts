
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { QTHCRKWHFrmControllerService as QTHCRKWHFrmControllerService1 } from '../../services/qthcrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momIsSpecialUseFieldValueChanged'
})
export class Modalcontainer2114qthcrkwhmomIsSpecialUseFieldValueChangedHandler extends CommandHandler {
    constructor(
        public _QTHCRKWHFrmControllerService1: QTHCRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momIsSpecialUseFieldValueChanged', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/sfzy}'
                    ];
            return this.invoke(this._QTHCRKWHFrmControllerService1, 'momIsSpecialUseFieldValueChanged', args, context);
        });

    }
}