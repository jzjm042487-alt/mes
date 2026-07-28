
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { QTHCRKWHFrmControllerService as QTHCRKWHFrmControllerService1 } from '../../services/qthcrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'tabToolbarItemClick'
})
export class Modalcontainer2114qthcrkwhtabToolbarItemClickHandler extends CommandHandler {
    constructor(
        public _QTHCRKWHFrmControllerService1: QTHCRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('tabToolbarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._QTHCRKWHFrmControllerService1, 'tabToolbarItemClick', args, context);
        });

    }
}