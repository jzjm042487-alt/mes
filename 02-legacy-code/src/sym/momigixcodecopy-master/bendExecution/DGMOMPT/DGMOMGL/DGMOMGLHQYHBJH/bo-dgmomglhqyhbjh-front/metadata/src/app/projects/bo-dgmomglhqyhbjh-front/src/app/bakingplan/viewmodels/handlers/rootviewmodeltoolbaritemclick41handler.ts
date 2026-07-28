
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanFrmControllerService as BakingPlanFrmControllerService1 } from '../../services/bakingplan_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick41'
})
export class rootviewmodeltoolBarItemClick41Handler extends CommandHandler {
    constructor(
        public _BakingPlanFrmControllerService1: BakingPlanFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick4', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._BakingPlanFrmControllerService1, 'toolBarItemClick4', args, context);
        });

    }
}