
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { MoveStoreWHFrmControllerService as MoveStoreWHFrmControllerService1 } from '../../services/movestorewh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'buttonClick'
})
export class Modalcontainer5640movestorewhbuttonClickHandler extends CommandHandler {
    constructor(
        public _MoveStoreWHFrmControllerService1: MoveStoreWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('buttonClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}'
                    ];
            return this.invoke(this._MoveStoreWHFrmControllerService1, 'buttonClick', args, context);
        });

    }
}