
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DgYjyheatTreatmentZFromFrmControllerService as DgYjyheatTreatmentZFromFrmControllerService1 } from '../../services/dgyjyheattreatmentzfrom_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelselectOpenTk1'
})
export class rootviewmodelselectOpenTk1Handler extends CommandHandler {
    constructor(
        public _DgYjyheatTreatmentZFromFrmControllerService1: DgYjyheatTreatmentZFromFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('selectOpenTk', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DgYjyheatTreatmentZFromFrmControllerService1, 'selectOpenTk', args, context);
        });

    }
}