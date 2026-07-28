
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanWHFrmControllerService as BakingPlanWHFrmControllerService1 } from '../../services/bakingplanwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momWareHouseMomWareHouseMomWarehouseNameBeforeShow'
})
export class momWareHouseMomWareHouseMomWarehouseNameBeforeShowHandler extends CommandHandler {
    constructor(
        public _BakingPlanWHFrmControllerService1: BakingPlanWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momWareHouseMomWareHouseMomWarehouseNameBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/loaduserid}'
                    ];
            return this.invoke(this._BakingPlanWHFrmControllerService1, 'momWareHouseMomWareHouseMomWarehouseNameBeforeShow', args, context);
        });

    }
}