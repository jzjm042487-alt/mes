
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { UserConnectCardFrmControllerService as UserConnectCardFrmControllerService1 } from '../../services/userconnectcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod1'
})
export class Modalcontainer6481userconnectcardrootviewmodelmymethod1Handler extends CommandHandler {
    constructor(
        public _UserConnectCardFrmControllerService1: UserConnectCardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._UserConnectCardFrmControllerService1, 'mymethod', args, context);
        });

    }
}