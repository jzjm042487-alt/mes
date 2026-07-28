
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { YbcnjcsjcardFrmControllerService as YbcnjcsjcardFrmControllerService1 } from '../../services/ybcnjcsjcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class rootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _YbcnjcsjcardFrmControllerService1: YbcnjcsjcardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._YbcnjcsjcardFrmControllerService1, 'mysave', args, context);
        });

    }
}