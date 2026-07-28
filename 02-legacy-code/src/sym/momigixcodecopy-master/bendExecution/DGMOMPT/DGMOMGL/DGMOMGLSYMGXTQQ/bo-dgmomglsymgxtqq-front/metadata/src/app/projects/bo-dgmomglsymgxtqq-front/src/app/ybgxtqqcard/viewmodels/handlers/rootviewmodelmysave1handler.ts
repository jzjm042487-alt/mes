
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { YbgxtqqcardFrmControllerService as YbgxtqqcardFrmControllerService1 } from '../../services/ybgxtqqcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class rootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _YbgxtqqcardFrmControllerService1: YbgxtqqcardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._YbgxtqqcardFrmControllerService1, 'mysave', args, context);
        });

    }
}