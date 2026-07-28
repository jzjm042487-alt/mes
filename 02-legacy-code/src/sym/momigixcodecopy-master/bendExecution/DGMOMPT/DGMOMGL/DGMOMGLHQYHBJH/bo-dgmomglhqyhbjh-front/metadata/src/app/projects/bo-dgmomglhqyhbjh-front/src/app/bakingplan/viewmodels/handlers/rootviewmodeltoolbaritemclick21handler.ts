
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanFrmControllerService as BakingPlanFrmControllerService1 } from '../../services/bakingplan_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick21'
})
export class rootviewmodeltoolBarItemClick21Handler extends CommandHandler {
    constructor(
        public _BakingPlanFrmControllerService1: BakingPlanFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._BakingPlanFrmControllerService1, 'toolBarItemClick2', args, context);
        });

    }
}