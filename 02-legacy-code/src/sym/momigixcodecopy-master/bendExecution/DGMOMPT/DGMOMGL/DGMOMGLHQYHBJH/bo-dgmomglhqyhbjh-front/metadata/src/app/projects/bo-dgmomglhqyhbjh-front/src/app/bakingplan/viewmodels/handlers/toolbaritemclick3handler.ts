
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanFrmControllerService as BakingPlanFrmControllerService1 } from '../../services/bakingplan_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick3'
})
export class toolBarItemClick3Handler extends CommandHandler {
    constructor(
        public _BakingPlanFrmControllerService1: BakingPlanFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick3', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._BakingPlanFrmControllerService1, 'toolBarItemClick3', args, context);
        });

    }
}