
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJPDRWWHFrmControllerService as LJPDRWWHFrmControllerService1 } from '../../services/ljpdrwwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow'
})
export class Modalcontainer4053ljpdrwwhmomReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShowHandler extends CommandHandler {
    constructor(
        public _LJPDRWWHFrmControllerService1: LJPDRWWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ckId}'
                    ];
            return this.invoke(this._LJPDRWWHFrmControllerService1, 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow', args, context);
        });

    }
}