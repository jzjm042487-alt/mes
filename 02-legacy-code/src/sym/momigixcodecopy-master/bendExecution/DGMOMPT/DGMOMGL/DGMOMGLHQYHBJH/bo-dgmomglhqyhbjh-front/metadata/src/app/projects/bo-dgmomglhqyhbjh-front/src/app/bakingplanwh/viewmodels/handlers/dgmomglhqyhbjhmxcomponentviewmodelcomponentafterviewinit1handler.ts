
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanWHFrmControllerService as BakingPlanWHFrmControllerService1 } from '../../services/bakingplanwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit1'
})
export class dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit1Handler extends CommandHandler {
    constructor(
        public _BakingPlanWHFrmControllerService1: BakingPlanWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('componentAfterViewInit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ckid}'
                    ];
            return this.invoke(this._BakingPlanWHFrmControllerService1, 'componentAfterViewInit', args, context);
        });

    }
}