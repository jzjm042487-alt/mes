
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { QTHCRKWHFrmControllerService as QTHCRKWHFrmControllerService1 } from '../../services/qthcrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momAssignmentGroupLookupPicking'
})
export class Modalcontainer2114qthcrkwhmomAssignmentGroupLookupPickingHandler extends CommandHandler {
    constructor(
        public _QTHCRKWHFrmControllerService1: QTHCRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momAssignmentGroupLookupPicking', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/EmployeeId}'
                    ];
            return this.invoke(this._QTHCRKWHFrmControllerService1, 'momAssignmentGroupLookupPicking', args, context);
        });

    }
}