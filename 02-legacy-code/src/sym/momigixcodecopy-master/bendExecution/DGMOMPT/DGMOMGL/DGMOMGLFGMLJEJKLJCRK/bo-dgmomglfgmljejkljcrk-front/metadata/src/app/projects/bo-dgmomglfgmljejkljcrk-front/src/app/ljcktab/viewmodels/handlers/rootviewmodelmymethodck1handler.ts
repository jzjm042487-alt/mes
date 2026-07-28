
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJCKTABFrmControllerService as LJCKTABFrmControllerService1 } from '../../services/ljcktab_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethodCK1'
})
export class rootviewmodelmymethodCK1Handler extends CommandHandler {
    constructor(
        public _LJCKTABFrmControllerService1: LJCKTABFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethodCK', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._LJCKTABFrmControllerService1, 'mymethodCK', args, context);
        });

    }
}