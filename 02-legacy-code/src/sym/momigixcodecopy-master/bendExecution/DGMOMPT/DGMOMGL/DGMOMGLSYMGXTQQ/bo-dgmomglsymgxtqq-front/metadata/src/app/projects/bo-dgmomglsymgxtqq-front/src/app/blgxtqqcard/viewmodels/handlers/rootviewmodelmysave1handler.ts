
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BlgxtqqcardFrmControllerService as BlgxtqqcardFrmControllerService1 } from '../../services/blgxtqqcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class rootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _BlgxtqqcardFrmControllerService1: BlgxtqqcardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._BlgxtqqcardFrmControllerService1, 'mysave', args, context);
        });

    }
}