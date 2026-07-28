
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLYKRWCardFrmControllerService as DGMOMGLYKRWCardFrmControllerService1 } from '../../services/dgmomglykrwcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging1'
})
export class Modalcontainer1923dgmomglykrwcardbasicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLYKRWCardFrmControllerService1: DGMOMGLYKRWCardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/userid}'
                    ];
            return this.invoke(this._DGMOMGLYKRWCardFrmControllerService1, 'momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging', args, context);
        });

    }
}