
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanWHFrmControllerService as BakingPlanWHFrmControllerService1 } from '../../services/bakingplanwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged'
})
export class momTemplateIdMomTemplateIdMomTemplateNameFieldValueChangedHandler extends CommandHandler {
    constructor(
        public _BakingPlanWHFrmControllerService1: BakingPlanWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/storid}', 
                '{COMMAND~/params/templatenameid}', 
                '{COMMAND~/params/mainid}'
                    ];
            return this.invoke(this._BakingPlanWHFrmControllerService1, 'momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged', args, context);
        });

    }
}