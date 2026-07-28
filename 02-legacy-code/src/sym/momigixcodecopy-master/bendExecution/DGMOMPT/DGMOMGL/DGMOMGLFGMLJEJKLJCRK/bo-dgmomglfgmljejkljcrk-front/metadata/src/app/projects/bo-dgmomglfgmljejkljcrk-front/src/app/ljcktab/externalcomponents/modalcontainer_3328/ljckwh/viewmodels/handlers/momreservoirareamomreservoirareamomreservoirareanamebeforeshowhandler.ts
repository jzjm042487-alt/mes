
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJCKWHFrmControllerService as LJCKWHFrmControllerService1 } from '../../services/ljckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow'
})
export class Modalcontainer3328ljckwhmomReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShowHandler extends CommandHandler {
    constructor(
        public _LJCKWHFrmControllerService1: LJCKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}'
                    ];
            return this.invoke(this._LJCKWHFrmControllerService1, 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow', args, context);
        });

    }
}