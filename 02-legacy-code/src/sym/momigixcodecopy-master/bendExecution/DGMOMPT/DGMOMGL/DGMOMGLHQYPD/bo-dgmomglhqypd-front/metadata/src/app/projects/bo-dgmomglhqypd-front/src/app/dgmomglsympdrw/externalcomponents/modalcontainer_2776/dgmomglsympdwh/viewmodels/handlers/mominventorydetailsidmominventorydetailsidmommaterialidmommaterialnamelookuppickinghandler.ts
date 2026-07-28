
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMPDWHFrmControllerService as DGMOMGLSYMPDWHFrmControllerService1 } from '../../services/dgmomglsympdwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPicking'
})
export class Modalcontainer2776dgmomglsympdwhmomInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPickingHandler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMPDWHFrmControllerService1: DGMOMGLSYMPDWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPicking', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/momWareHouseId}', 
                '{COMMAND~/params/MomDesignatedPeopleId}'
                    ];
            return this.invoke(this._DGMOMGLSYMPDWHFrmControllerService1, 'momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPicking', args, context);
        });

    }
}