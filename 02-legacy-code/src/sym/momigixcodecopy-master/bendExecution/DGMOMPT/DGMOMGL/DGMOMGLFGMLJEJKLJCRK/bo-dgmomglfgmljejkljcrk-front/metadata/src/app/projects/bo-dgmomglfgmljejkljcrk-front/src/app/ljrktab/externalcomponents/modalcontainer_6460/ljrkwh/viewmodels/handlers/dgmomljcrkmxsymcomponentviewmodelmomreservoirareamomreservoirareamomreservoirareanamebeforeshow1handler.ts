
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'dgmomljcrkmxsymcomponentviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow1'
})
export class Modalcontainer6460ljrkwhdgmomljcrkmxsymcomponentviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow1Handler extends CommandHandler {
    constructor(
        public _LJRKWHFrmControllerService1: LJRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}'
                    ];
            return this.invoke(this._LJRKWHFrmControllerService1, 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow', args, context);
        });

    }
}