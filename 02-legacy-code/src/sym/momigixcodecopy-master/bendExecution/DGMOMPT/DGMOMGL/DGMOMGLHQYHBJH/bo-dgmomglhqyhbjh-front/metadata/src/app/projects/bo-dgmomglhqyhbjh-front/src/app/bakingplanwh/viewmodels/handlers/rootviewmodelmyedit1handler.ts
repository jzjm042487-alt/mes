
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanWHFrmControllerService as BakingPlanWHFrmControllerService1 } from '../../services/bakingplanwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyedit1'
})
export class rootviewmodelmyedit1Handler extends CommandHandler {
    constructor(
        public _BakingPlanWHFrmControllerService1: BakingPlanWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myedit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/momBakingStatus}'
                    ];
            return this.invoke(this._BakingPlanWHFrmControllerService1, 'myedit', args, context);
        });

    }
}