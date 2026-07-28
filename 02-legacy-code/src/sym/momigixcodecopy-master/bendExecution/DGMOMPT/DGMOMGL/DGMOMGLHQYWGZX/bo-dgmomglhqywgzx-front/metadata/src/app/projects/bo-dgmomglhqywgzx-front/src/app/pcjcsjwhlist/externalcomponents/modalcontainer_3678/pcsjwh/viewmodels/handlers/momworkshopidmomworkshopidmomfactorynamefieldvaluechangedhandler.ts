
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PCSJWHFrmControllerService as PCSJWHFrmControllerService1 } from '../../services/pcsjwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged'
})
export class Modalcontainer3678pcsjwhmomWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChangedHandler extends CommandHandler {
    constructor(
        public _PCSJWHFrmControllerService1: PCSJWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._PCSJWHFrmControllerService1, 'momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged', args, context);
        });

    }
}