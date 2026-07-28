
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJCKWHFrmControllerService as LJCKWHFrmControllerService1 } from '../../services/ljckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged'
})
export class Modalcontainer3328ljckwhmomReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChangedHandler extends CommandHandler {
    constructor(
        public _LJCKWHFrmControllerService1: LJCKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJCKWHFrmControllerService1, 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged', args, context);
        });

    }
}