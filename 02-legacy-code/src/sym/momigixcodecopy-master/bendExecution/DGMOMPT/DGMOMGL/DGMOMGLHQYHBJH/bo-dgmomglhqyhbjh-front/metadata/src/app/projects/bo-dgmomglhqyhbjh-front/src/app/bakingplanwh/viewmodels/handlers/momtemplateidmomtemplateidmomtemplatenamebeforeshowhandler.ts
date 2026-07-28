
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanWHFrmControllerService as BakingPlanWHFrmControllerService1 } from '../../services/bakingplanwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momTemplateIdMomTemplateIdMomTemplateNameBeforeShow'
})
export class momTemplateIdMomTemplateIdMomTemplateNameBeforeShowHandler extends CommandHandler {
    constructor(
        public _BakingPlanWHFrmControllerService1: BakingPlanWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momTemplateIdMomTemplateIdMomTemplateNameBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/storid}'
                    ];
            return this.invoke(this._BakingPlanWHFrmControllerService1, 'momTemplateIdMomTemplateIdMomTemplateNameBeforeShow', args, context);
        });

    }
}