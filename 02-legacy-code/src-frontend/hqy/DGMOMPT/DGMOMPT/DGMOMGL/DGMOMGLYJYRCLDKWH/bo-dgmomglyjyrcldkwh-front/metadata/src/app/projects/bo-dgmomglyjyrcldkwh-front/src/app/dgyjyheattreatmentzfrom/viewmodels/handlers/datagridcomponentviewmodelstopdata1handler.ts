
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DgYjyheatTreatmentZFromFrmControllerService as DgYjyheatTreatmentZFromFrmControllerService1 } from '../../services/dgyjyheattreatmentzfrom_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridcomponentviewmodelstopdata1'
})
export class datagridcomponentviewmodelstopdata1Handler extends CommandHandler {
    constructor(
        public _DgYjyheatTreatmentZFromFrmControllerService1: DgYjyheatTreatmentZFromFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('stopdata', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DgYjyheatTreatmentZFromFrmControllerService1, 'stopdata', args, context);
        });

    }
}