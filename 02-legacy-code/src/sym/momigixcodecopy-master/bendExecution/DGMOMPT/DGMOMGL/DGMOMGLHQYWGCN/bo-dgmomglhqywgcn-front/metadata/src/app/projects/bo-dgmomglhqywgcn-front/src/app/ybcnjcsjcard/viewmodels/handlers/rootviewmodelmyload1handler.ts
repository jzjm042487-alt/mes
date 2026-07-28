
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { YbcnjcsjcardFrmControllerService as YbcnjcsjcardFrmControllerService1 } from '../../services/ybcnjcsjcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload1'
})
export class rootviewmodelmyload1Handler extends CommandHandler {
    constructor(
        public _YbcnjcsjcardFrmControllerService1: YbcnjcsjcardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._YbcnjcsjcardFrmControllerService1, 'myload', args, context);
        });

    }
}