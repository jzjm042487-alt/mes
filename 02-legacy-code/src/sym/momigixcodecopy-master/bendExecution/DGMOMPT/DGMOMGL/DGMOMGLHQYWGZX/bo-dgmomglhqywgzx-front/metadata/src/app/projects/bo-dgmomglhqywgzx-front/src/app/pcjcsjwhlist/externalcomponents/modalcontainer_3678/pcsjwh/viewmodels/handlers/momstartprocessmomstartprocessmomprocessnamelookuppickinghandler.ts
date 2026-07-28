
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PCSJWHFrmControllerService as PCSJWHFrmControllerService1 } from '../../services/pcsjwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momStartProcessMomStartProcessMomProcessNameLookupPicking'
})
export class Modalcontainer3678pcsjwhmomStartProcessMomStartProcessMomProcessNameLookupPickingHandler extends CommandHandler {
    constructor(
        public _PCSJWHFrmControllerService1: PCSJWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momStartProcessMomStartProcessMomProcessNameLookupPicking', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/gcId}'
                    ];
            return this.invoke(this._PCSJWHFrmControllerService1, 'momStartProcessMomStartProcessMomProcessNameLookupPicking', args, context);
        });

    }
}