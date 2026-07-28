
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { YbgxtqqcardFrmControllerService as YbgxtqqcardFrmControllerService1 } from '../../services/ybgxtqqcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload1'
})
export class rootviewmodelmyload1Handler extends CommandHandler {
    constructor(
        public _YbgxtqqcardFrmControllerService1: YbgxtqqcardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._YbgxtqqcardFrmControllerService1, 'myload', args, context);
        });

    }
}