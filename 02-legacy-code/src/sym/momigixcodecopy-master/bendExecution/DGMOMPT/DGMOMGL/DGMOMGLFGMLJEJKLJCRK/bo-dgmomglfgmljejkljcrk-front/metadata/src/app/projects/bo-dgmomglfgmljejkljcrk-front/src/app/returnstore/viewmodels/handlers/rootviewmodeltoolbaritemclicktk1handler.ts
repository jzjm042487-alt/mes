
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ReturnstoreFrmControllerService as ReturnstoreFrmControllerService1 } from '../../services/returnstore_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClickTK1'
})
export class rootviewmodeltoolBarItemClickTK1Handler extends CommandHandler {
    constructor(
        public _ReturnstoreFrmControllerService1: ReturnstoreFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClickTK', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._ReturnstoreFrmControllerService1, 'toolBarItemClickTK', args, context);
        });

    }
}