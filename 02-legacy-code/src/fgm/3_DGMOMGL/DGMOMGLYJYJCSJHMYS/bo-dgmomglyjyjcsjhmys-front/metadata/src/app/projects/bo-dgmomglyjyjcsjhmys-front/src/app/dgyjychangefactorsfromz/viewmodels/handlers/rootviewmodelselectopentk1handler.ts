
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DgYjyChangeFactorsFromZFrmControllerService as DgYjyChangeFactorsFromZFrmControllerService1 } from '../../services/dgyjychangefactorsfromz_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelselectOpenTk1'
})
export class rootviewmodelselectOpenTk1Handler extends CommandHandler {
    constructor(
        public _DgYjyChangeFactorsFromZFrmControllerService1: DgYjyChangeFactorsFromZFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('selectOpenTk', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DgYjyChangeFactorsFromZFrmControllerService1, 'selectOpenTk', args, context);
        });

    }
}