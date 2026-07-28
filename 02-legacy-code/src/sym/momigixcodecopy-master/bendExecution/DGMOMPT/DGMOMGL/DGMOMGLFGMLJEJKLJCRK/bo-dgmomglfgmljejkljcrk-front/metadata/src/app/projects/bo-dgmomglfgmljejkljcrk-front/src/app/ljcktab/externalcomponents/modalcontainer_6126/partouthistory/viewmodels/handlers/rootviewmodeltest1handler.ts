
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PartOuthistoryFrmControllerService as PartOuthistoryFrmControllerService1 } from '../../services/partouthistory_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltest1'
})
export class Modalcontainer6126partouthistoryrootviewmodeltest1Handler extends CommandHandler {
    constructor(
        public _PartOuthistoryFrmControllerService1: PartOuthistoryFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('test', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._PartOuthistoryFrmControllerService1, 'test', args, context);
        });

    }
}