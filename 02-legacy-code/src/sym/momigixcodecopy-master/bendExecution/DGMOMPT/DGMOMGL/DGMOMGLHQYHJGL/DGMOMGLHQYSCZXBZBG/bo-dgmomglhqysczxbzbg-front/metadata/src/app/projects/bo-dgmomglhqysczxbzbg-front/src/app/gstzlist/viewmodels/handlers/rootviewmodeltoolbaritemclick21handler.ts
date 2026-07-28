
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GSTZLISTFrmControllerService as GSTZLISTFrmControllerService1 } from '../../services/gstzlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick21'
})
export class rootviewmodeltoolBarItemClick21Handler extends CommandHandler {
    constructor(
        public _GSTZLISTFrmControllerService1: GSTZLISTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._GSTZLISTFrmControllerService1, 'toolBarItemClick2', args, context);
        });

    }
}