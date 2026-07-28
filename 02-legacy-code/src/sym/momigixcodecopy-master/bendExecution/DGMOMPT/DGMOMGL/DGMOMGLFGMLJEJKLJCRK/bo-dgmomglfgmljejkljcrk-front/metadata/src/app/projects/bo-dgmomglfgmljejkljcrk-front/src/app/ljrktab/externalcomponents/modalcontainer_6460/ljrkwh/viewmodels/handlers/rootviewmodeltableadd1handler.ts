
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltableAdd1'
})
export class Modalcontainer6460ljrkwhrootviewmodeltableAdd1Handler extends CommandHandler {
    constructor(
        public _LJRKWHFrmControllerService1: LJRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('tableAdd', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJRKWHFrmControllerService1, 'tableAdd', args, context);
        });

    }
}