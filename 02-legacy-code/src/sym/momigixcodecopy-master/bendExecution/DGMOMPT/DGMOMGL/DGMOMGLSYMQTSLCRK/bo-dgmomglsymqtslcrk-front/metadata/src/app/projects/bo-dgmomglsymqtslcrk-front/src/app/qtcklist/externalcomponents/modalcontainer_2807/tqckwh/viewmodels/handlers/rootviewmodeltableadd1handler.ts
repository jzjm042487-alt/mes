
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { TQCKWHFrmControllerService as TQCKWHFrmControllerService1 } from '../../services/tqckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltableAdd1'
})
export class Modalcontainer2807tqckwhrootviewmodeltableAdd1Handler extends CommandHandler {
    constructor(
        public _TQCKWHFrmControllerService1: TQCKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('tableAdd', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._TQCKWHFrmControllerService1, 'tableAdd', args, context);
        });

    }
}