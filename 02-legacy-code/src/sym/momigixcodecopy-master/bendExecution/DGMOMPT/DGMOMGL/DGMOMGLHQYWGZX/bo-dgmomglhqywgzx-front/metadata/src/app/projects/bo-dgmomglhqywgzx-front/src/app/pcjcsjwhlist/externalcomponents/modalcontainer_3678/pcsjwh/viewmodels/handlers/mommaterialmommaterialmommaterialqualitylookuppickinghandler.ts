
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PCSJWHFrmControllerService as PCSJWHFrmControllerService1 } from '../../services/pcsjwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momMaterialMomMaterialMomMaterialQualityLookupPicking'
})
export class Modalcontainer3678pcsjwhmomMaterialMomMaterialMomMaterialQualityLookupPickingHandler extends CommandHandler {
    constructor(
        public _PCSJWHFrmControllerService1: PCSJWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momMaterialMomMaterialMomMaterialQualityLookupPicking', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/gcId}'
                    ];
            return this.invoke(this._PCSJWHFrmControllerService1, 'momMaterialMomMaterialMomMaterialQualityLookupPicking', args, context);
        });

    }
}