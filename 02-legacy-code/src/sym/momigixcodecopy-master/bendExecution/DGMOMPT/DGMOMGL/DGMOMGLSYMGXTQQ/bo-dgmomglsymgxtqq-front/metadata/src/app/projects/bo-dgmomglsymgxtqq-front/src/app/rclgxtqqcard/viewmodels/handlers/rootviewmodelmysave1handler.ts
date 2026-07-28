
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { RclgxtqqcardFrmControllerService as RclgxtqqcardFrmControllerService1 } from '../../services/rclgxtqqcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class rootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _RclgxtqqcardFrmControllerService1: RclgxtqqcardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._RclgxtqqcardFrmControllerService1, 'mysave', args, context);
        });

    }
}