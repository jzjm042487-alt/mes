
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { SycnjcsjcardFrmControllerService as SycnjcsjcardFrmControllerService1 } from '../../services/sycnjcsjcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload1'
})
export class rootviewmodelmyload1Handler extends CommandHandler {
    constructor(
        public _SycnjcsjcardFrmControllerService1: SycnjcsjcardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._SycnjcsjcardFrmControllerService1, 'myload', args, context);
        });

    }
}