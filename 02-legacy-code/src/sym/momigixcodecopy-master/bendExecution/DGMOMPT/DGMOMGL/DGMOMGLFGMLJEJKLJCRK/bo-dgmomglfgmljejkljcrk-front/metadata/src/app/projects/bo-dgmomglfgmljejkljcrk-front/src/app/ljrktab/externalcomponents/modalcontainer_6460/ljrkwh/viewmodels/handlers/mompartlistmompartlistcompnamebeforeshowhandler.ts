
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momPartListMomPartListCompNameBeforeShow'
})
export class Modalcontainer6460ljrkwhmomPartListMomPartListCompNameBeforeShowHandler extends CommandHandler {
    constructor(
        public _LJRKWHFrmControllerService1: LJRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momPartListMomPartListCompNameBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}', 
                '{COMMAND~/params/momstoreid}', 
                '{COMMAND~/params/componentdrawing}'
                    ];
            return this.invoke(this._LJRKWHFrmControllerService1, 'momPartListMomPartListCompNameBeforeShow', args, context);
        });

    }
}