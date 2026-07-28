
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMHJGLWHFrmControllerService as DGMOMGLSYMHJGLWHFrmControllerService1 } from '../../services/dgmomglsymhjglwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking'
})
export class Modalcontainer6733dgmomglsymhjglwhmomReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPickingHandler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMHJGLWHFrmControllerService1: DGMOMGLSYMHJGLWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}'
                    ];
            return this.invoke(this._DGMOMGLSYMHJGLWHFrmControllerService1, 'momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking', args, context);
        });

    }
}