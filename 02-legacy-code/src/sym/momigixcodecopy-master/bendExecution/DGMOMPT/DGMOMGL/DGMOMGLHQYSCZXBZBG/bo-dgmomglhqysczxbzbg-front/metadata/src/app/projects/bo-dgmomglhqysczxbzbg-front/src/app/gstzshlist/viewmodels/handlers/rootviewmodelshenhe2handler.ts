
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GSTZSHLISTFrmControllerService as GSTZSHLISTFrmControllerService1 } from '../../services/gstzshlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelshenhe2'
})
export class rootviewmodelshenhe2Handler extends CommandHandler {
    constructor(
        public _GSTZSHLISTFrmControllerService1: GSTZSHLISTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('shenhe', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/flag}'
                    ];
            return this.invoke(this._GSTZSHLISTFrmControllerService1, 'shenhe', args, context);
        });

    }
}