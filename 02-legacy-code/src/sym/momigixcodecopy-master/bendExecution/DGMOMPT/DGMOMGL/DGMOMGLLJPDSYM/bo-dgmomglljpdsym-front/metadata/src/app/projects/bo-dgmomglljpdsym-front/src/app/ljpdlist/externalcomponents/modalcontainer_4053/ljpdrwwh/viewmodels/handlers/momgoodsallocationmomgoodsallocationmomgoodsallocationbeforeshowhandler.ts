
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJPDRWWHFrmControllerService as LJPDRWWHFrmControllerService1 } from '../../services/ljpdrwwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow'
})
export class Modalcontainer4053ljpdrwwhmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShowHandler extends CommandHandler {
    constructor(
        public _LJPDRWWHFrmControllerService1: LJPDRWWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ckId}', 
                '{COMMAND~/params/kqId}'
                    ];
            return this.invoke(this._LJPDRWWHFrmControllerService1, 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow', args, context);
        });

    }
}