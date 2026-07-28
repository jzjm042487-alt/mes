
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { MoveStoreWHFrmControllerService as MoveStoreWHFrmControllerService1 } from '../../services/movestorewh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShow'
})
export class Modalcontainer5640movestorewhmomGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShowHandler extends CommandHandler {
    constructor(
        public _MoveStoreWHFrmControllerService1: MoveStoreWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShow', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._MoveStoreWHFrmControllerService1, 'momGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShow', args, context);
        });

    }
}