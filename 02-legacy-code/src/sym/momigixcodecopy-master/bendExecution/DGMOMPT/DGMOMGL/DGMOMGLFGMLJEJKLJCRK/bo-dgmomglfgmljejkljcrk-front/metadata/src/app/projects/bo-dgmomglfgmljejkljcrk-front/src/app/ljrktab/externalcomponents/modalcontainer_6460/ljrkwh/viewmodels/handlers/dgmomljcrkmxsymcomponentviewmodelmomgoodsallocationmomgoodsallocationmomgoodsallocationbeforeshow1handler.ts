
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'dgmomljcrkmxsymcomponentviewmodelmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow1'
})
export class Modalcontainer6460ljrkwhdgmomljcrkmxsymcomponentviewmodelmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow1Handler extends CommandHandler {
    constructor(
        public _LJRKWHFrmControllerService1: LJRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}', 
                '{COMMAND~/params/reservoirareaid}'
                    ];
            return this.invoke(this._LJRKWHFrmControllerService1, 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow', args, context);
        });

    }
}