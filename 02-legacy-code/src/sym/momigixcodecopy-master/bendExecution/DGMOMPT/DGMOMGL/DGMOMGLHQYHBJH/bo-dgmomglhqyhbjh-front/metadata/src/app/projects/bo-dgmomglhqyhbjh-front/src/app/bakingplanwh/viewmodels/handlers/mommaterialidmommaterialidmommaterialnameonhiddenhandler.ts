
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanWHFrmControllerService as BakingPlanWHFrmControllerService1 } from '../../services/bakingplanwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momMaterialIDMomMaterialIDMomMaterialNameOnHidden'
})
export class momMaterialIDMomMaterialIDMomMaterialNameOnHiddenHandler extends CommandHandler {
    constructor(
        public _BakingPlanWHFrmControllerService1: BakingPlanWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momMaterialIDMomMaterialIDMomMaterialNameOnHidden', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ckid}', 
                '{COMMAND~/params/wlid}', 
                '{COMMAND~/params/childId}'
                    ];
            return this.invoke(this._BakingPlanWHFrmControllerService1, 'momMaterialIDMomMaterialIDMomMaterialNameOnHidden', args, context);
        });

    }
}