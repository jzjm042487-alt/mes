
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanWHFrmControllerService as BakingPlanWHFrmControllerService1 } from '../../services/bakingplanwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momNumberFieldValueChanged'
})
export class momNumberFieldValueChangedHandler extends CommandHandler {
    constructor(
        public _BakingPlanWHFrmControllerService1: BakingPlanWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momNumberFieldValueChanged', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/num}', 
                '{COMMAND~/params/hbkc}'
                    ];
            return this.invoke(this._BakingPlanWHFrmControllerService1, 'momNumberFieldValueChanged', args, context);
        });

    }
}