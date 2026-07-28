
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { QTHCRKWHFrmControllerService as QTHCRKWHFrmControllerService1 } from '../../services/qthcrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanged'
})
export class Modalcontainer2114qthcrkwhmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChangedHandler extends CommandHandler {
    constructor(
        public _QTHCRKWHFrmControllerService1: QTHCRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanged', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/wlname}'
                    ];
            return this.invoke(this._QTHCRKWHFrmControllerService1, 'momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanged', args, context);
        });

    }
}