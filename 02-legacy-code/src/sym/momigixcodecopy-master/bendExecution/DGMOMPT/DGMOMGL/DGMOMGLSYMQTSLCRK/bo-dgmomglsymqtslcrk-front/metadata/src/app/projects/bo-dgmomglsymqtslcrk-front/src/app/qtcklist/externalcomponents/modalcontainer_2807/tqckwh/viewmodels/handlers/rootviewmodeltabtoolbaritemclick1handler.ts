
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { TQCKWHFrmControllerService as TQCKWHFrmControllerService1 } from '../../services/tqckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltabToolbarItemClick1'
})
export class Modalcontainer2807tqckwhrootviewmodeltabToolbarItemClick1Handler extends CommandHandler {
    constructor(
        public _TQCKWHFrmControllerService1: TQCKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('tabToolbarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._TQCKWHFrmControllerService1, 'tabToolbarItemClick', args, context);
        });

    }
}