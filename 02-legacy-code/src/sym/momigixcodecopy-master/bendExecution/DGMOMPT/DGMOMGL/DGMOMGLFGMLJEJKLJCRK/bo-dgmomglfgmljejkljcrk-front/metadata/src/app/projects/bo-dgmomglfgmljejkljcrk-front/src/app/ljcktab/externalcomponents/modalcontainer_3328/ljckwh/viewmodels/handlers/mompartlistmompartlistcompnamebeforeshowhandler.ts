
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJCKWHFrmControllerService as LJCKWHFrmControllerService1 } from '../../services/ljckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momPartListMomPartListCompNameBeforeShow'
})
export class Modalcontainer3328ljckwhmomPartListMomPartListCompNameBeforeShowHandler extends CommandHandler {
    constructor(
        public _LJCKWHFrmControllerService1: LJCKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momPartListMomPartListCompNameBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}', 
                '{COMMAND~/params/momstoreidck}'
                    ];
            return this.invoke(this._LJCKWHFrmControllerService1, 'momPartListMomPartListCompNameBeforeShow', args, context);
        });

    }
}