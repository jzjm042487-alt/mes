
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanFrmControllerService as BakingPlanFrmControllerService1 } from '../../services/bakingplan_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyclick1'
})
export class rootviewmodelmyclick1Handler extends CommandHandler {
    constructor(
        public _BakingPlanFrmControllerService1: BakingPlanFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myclick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/state}'
                    ];
            return this.invoke(this._BakingPlanFrmControllerService1, 'myclick', args, context);
        });

    }
}