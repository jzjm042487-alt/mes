
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJCKWHFrmControllerService as LJCKWHFrmControllerService1 } from '../../services/ljckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameClear1'
})
export class Modalcontainer3328ljckwhbasicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameClear1Handler extends CommandHandler {
    constructor(
        public _LJCKWHFrmControllerService1: LJCKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momWarehouseIdMomWarehouseIdMomWarehouseNameClear', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJCKWHFrmControllerService1, 'momWarehouseIdMomWarehouseIdMomWarehouseNameClear', args, context);
        });

    }
}