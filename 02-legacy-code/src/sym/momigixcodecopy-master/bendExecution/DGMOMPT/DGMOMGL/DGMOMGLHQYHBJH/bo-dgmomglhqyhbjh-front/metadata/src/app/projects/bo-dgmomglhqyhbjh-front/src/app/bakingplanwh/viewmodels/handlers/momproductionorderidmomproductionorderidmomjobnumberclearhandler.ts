
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanWHFrmControllerService as BakingPlanWHFrmControllerService1 } from '../../services/bakingplanwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momProductionOrderIdMomProductionOrderIdmomJobNumberClear'
})
export class momProductionOrderIdMomProductionOrderIdmomJobNumberClearHandler extends CommandHandler {
    constructor(
        public _BakingPlanWHFrmControllerService1: BakingPlanWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momProductionOrderIdMomProductionOrderIdmomJobNumberClear', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._BakingPlanWHFrmControllerService1, 'momProductionOrderIdMomProductionOrderIdmomJobNumberClear', args, context);
        });

    }
}