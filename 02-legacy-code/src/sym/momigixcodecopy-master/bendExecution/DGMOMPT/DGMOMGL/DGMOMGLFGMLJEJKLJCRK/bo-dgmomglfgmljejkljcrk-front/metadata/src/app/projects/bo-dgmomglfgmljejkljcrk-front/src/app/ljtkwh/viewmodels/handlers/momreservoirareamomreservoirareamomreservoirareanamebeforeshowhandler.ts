
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJTKWHFrmControllerService as LJTKWHFrmControllerService1 } from '../../services/ljtkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow'
})
export class momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShowHandler extends CommandHandler {
    constructor(
        public _LJTKWHFrmControllerService1: LJTKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}'
                    ];
            return this.invoke(this._LJTKWHFrmControllerService1, 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow', args, context);
        });

    }
}