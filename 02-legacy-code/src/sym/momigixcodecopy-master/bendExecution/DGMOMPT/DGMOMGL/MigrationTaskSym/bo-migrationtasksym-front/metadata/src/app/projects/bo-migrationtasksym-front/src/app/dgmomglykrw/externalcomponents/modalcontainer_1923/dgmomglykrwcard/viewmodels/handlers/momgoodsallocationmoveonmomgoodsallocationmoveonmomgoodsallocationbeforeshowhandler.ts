
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLYKRWCardFrmControllerService as DGMOMGLYKRWCardFrmControllerService1 } from '../../services/dgmomglykrwcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow'
})
export class Modalcontainer1923dgmomglykrwcardmomGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShowHandler extends CommandHandler {
    constructor(
        public _DGMOMGLYKRWCardFrmControllerService1: DGMOMGLYKRWCardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ckid}'
                    ];
            return this.invoke(this._DGMOMGLYKRWCardFrmControllerService1, 'momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow', args, context);
        });

    }
}