
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJTKWHFrmControllerService as LJTKWHFrmControllerService1 } from '../../services/ljtkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltableAdd1'
})
export class rootviewmodeltableAdd1Handler extends CommandHandler {
    constructor(
        public _LJTKWHFrmControllerService1: LJTKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('tableAdd', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJTKWHFrmControllerService1, 'tableAdd', args, context);
        });

    }
}