
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMPDWHFrmControllerService as DGMOMGLSYMPDWHFrmControllerService1 } from '../../services/dgmomglsympdwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking1'
})
export class Modalcontainer2776dgmomglsympdwhbasicformviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMPDWHFrmControllerService1: DGMOMGLSYMPDWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/momWareHouseId}'
                    ];
            return this.invoke(this._DGMOMGLSYMPDWHFrmControllerService1, 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking', args, context);
        });

    }
}