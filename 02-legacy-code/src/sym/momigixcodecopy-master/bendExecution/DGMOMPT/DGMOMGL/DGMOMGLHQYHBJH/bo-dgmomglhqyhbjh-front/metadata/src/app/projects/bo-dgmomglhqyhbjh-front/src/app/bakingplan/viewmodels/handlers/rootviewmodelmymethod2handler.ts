
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanFrmControllerService as BakingPlanFrmControllerService1 } from '../../services/bakingplan_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod2'
})
export class rootviewmodelmymethod2Handler extends CommandHandler {
    constructor(
        public _BakingPlanFrmControllerService1: BakingPlanFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}', 
                '{COMMAND~/params/state}', 
                '{COMMAND~/params/component}', 
                '{COMMAND~/params/grid}'
                    ];
            return this.invoke(this._BakingPlanFrmControllerService1, 'mymethod', args, context);
        });

    }
}