
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJTKWHFrmControllerService as LJTKWHFrmControllerService1 } from '../../services/ljtkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow'
})
export class momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShowHandler extends CommandHandler {
    constructor(
        public _LJTKWHFrmControllerService1: LJTKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}', 
                '{COMMAND~/params/reservoirareaid}'
                    ];
            return this.invoke(this._LJTKWHFrmControllerService1, 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow', args, context);
        });

    }
}