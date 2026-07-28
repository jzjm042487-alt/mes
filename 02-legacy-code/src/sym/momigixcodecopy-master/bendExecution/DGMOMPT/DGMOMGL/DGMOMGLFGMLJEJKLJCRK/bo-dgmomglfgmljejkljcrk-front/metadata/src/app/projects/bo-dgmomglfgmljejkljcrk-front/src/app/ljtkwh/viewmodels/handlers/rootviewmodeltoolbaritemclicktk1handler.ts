
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJTKWHFrmControllerService as LJTKWHFrmControllerService1 } from '../../services/ljtkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClicktk1'
})
export class rootviewmodeltoolBarItemClicktk1Handler extends CommandHandler {
    constructor(
        public _LJTKWHFrmControllerService1: LJTKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClicktk', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJTKWHFrmControllerService1, 'toolBarItemClicktk', args, context);
        });

    }
}