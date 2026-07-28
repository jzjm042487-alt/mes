
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { OverdueQuerySYMFrmControllerService as OverdueQuerySYMFrmControllerService1 } from '../../services/overduequerysym_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick1'
})
export class rootviewmodeltoolBarItemClick1Handler extends CommandHandler {
    constructor(
        public _OverdueQuerySYMFrmControllerService1: OverdueQuerySYMFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainid}'
                    ];
            return this.invoke(this._OverdueQuerySYMFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}