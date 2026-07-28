
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { TQCKWHFrmControllerService as TQCKWHFrmControllerService1 } from '../../services/tqckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momApplicantLookupPicking'
})
export class Modalcontainer2807tqckwhmomApplicantLookupPickingHandler extends CommandHandler {
    constructor(
        public _TQCKWHFrmControllerService1: TQCKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momApplicantLookupPicking', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/groupid}', 
                '{COMMAND~/params/type}'
                    ];
            return this.invoke(this._TQCKWHFrmControllerService1, 'momApplicantLookupPicking', args, context);
        });

    }
}