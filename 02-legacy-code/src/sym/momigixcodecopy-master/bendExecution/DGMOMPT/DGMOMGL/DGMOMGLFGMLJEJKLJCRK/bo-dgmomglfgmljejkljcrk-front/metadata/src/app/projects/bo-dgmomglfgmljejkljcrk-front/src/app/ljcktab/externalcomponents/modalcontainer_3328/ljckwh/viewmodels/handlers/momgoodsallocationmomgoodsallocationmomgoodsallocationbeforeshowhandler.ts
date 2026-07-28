
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJCKWHFrmControllerService as LJCKWHFrmControllerService1 } from '../../services/ljckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow'
})
export class Modalcontainer3328ljckwhmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShowHandler extends CommandHandler {
    constructor(
        public _LJCKWHFrmControllerService1: LJCKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}', 
                '{COMMAND~/params/reservoirareaidck}'
                    ];
            return this.invoke(this._LJCKWHFrmControllerService1, 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow', args, context);
        });

    }
}