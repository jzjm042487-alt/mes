
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PCSJWHFrmControllerService as PCSJWHFrmControllerService1 } from '../../services/pcsjwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momEndProcessMomEndProcessMomProcessNameLookupPicking'
})
export class Modalcontainer3678pcsjwhmomEndProcessMomEndProcessMomProcessNameLookupPickingHandler extends CommandHandler {
    constructor(
        public _PCSJWHFrmControllerService1: PCSJWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momEndProcessMomEndProcessMomProcessNameLookupPicking', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/gcId}'
                    ];
            return this.invoke(this._PCSJWHFrmControllerService1, 'momEndProcessMomEndProcessMomProcessNameLookupPicking', args, context);
        });

    }
}