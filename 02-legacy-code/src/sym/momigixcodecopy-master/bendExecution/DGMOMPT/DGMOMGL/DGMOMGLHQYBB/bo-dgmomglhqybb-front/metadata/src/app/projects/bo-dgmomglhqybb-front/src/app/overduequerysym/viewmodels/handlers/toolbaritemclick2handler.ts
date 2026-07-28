
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { OverdueQuerySYMFrmControllerService as OverdueQuerySYMFrmControllerService1 } from '../../services/overduequerysym_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick2'
})
export class toolBarItemClick2Handler extends CommandHandler {
    constructor(
        public _OverdueQuerySYMFrmControllerService1: OverdueQuerySYMFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._OverdueQuerySYMFrmControllerService1, 'toolBarItemClick2', args, context);
        });

    }
}