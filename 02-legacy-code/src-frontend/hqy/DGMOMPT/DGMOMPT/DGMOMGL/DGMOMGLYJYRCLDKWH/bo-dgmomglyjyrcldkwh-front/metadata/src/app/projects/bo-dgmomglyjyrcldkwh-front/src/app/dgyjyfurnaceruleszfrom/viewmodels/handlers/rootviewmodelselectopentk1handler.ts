
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DgYjyFurnaceRulesZFromFrmControllerService as DgYjyFurnaceRulesZFromFrmControllerService1 } from '../../services/dgyjyfurnaceruleszfrom_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelselectOpenTk1'
})
export class rootviewmodelselectOpenTk1Handler extends CommandHandler {
    constructor(
        public _DgYjyFurnaceRulesZFromFrmControllerService1: DgYjyFurnaceRulesZFromFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('selectOpenTk', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DgYjyFurnaceRulesZFromFrmControllerService1, 'selectOpenTk', args, context);
        });

    }
}