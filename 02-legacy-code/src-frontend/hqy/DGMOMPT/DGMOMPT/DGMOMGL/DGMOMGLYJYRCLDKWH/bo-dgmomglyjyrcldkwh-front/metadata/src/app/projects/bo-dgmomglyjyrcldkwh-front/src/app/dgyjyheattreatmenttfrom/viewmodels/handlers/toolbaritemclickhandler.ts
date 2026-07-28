
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DgYjyheatTreatmentTFromFrmControllerService as DgYjyheatTreatmentTFromFrmControllerService1 } from '../../services/dgyjyheattreatmenttfrom_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class toolBarItemClickHandler extends CommandHandler {
    constructor(
        public _DgYjyheatTreatmentTFromFrmControllerService1: DgYjyheatTreatmentTFromFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DgYjyheatTreatmentTFromFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}