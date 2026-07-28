
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanWHFrmControllerService as BakingPlanWHFrmControllerService1 } from '../../services/bakingplanwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick1'
})
export class rootviewmodeltoolBarItemClick1Handler extends CommandHandler {
    constructor(
        public _BakingPlanWHFrmControllerService1: BakingPlanWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainid}', 
                '{COMMAND~/params/a}', 
                '{COMMAND~/params/b}', 
                '{COMMAND~/params/c}'
                    ];
            return this.invoke(this._BakingPlanWHFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}