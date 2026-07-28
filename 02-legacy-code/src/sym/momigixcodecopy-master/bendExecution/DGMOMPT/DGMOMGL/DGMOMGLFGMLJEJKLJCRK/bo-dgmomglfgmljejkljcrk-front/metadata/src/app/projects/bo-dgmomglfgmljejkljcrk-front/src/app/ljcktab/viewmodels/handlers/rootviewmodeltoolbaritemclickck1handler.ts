
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJCKTABFrmControllerService as LJCKTABFrmControllerService1 } from '../../services/ljcktab_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClickCK1'
})
export class rootviewmodeltoolBarItemClickCK1Handler extends CommandHandler {
    constructor(
        public _LJCKTABFrmControllerService1: LJCKTABFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClickCK', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/value}'
                    ];
            return this.invoke(this._LJCKTABFrmControllerService1, 'toolBarItemClickCK', args, context);
        });

    }
}