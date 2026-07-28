
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { UserConnectCardFrmControllerService as UserConnectCardFrmControllerService1 } from '../../services/userconnectcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick1'
})
export class Modalcontainer6481userconnectcardrootviewmodeltoolBarItemClick1Handler extends CommandHandler {
    constructor(
        public _UserConnectCardFrmControllerService1: UserConnectCardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._UserConnectCardFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}