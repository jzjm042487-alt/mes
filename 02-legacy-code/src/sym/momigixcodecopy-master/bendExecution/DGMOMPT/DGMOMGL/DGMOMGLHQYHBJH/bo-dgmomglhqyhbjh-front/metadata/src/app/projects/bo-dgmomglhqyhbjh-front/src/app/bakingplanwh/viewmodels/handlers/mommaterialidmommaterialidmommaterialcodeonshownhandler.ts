
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanWHFrmControllerService as BakingPlanWHFrmControllerService1 } from '../../services/bakingplanwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momMaterialIDMomMaterialIDMomMaterialCodeOnShown'
})
export class momMaterialIDMomMaterialIDMomMaterialCodeOnShownHandler extends CommandHandler {
    constructor(
        public _BakingPlanWHFrmControllerService1: BakingPlanWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momMaterialIDMomMaterialIDMomMaterialCodeOnShown', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ckId}'
                    ];
            return this.invoke(this._BakingPlanWHFrmControllerService1, 'momMaterialIDMomMaterialIDMomMaterialCodeOnShown', args, context);
        });

    }
}