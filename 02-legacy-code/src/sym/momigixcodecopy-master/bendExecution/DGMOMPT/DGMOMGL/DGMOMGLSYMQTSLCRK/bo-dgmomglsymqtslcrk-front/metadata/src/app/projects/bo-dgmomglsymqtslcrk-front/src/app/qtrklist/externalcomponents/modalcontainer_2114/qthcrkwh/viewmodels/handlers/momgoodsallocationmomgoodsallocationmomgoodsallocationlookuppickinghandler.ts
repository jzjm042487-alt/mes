
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { QTHCRKWHFrmControllerService as QTHCRKWHFrmControllerService1 } from '../../services/qthcrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPicking'
})
export class Modalcontainer2114qthcrkwhmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPickingHandler extends CommandHandler {
    constructor(
        public _QTHCRKWHFrmControllerService1: QTHCRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPicking', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/momstoreid}', 
                '{COMMAND~/params/reservoirareaid}'
                    ];
            return this.invoke(this._QTHCRKWHFrmControllerService1, 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationLookupPicking', args, context);
        });

    }
}