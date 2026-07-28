
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { SyttqcardFrmControllerService as SyttqcardFrmControllerService1 } from '../../services/syttqcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class rootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _SyttqcardFrmControllerService1: SyttqcardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._SyttqcardFrmControllerService1, 'mysave', args, context);
        });

    }
}