
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GSTZWHFrmControllerService as GSTZWHFrmControllerService1 } from '../../services/gstzwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelsave1'
})
export class Modalcontainer3945gstzwhrootviewmodelsave1Handler extends CommandHandler {
    constructor(
        public _GSTZWHFrmControllerService1: GSTZWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('save', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._GSTZWHFrmControllerService1, 'save', args, context);
        });

    }
}