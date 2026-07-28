
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ReturnstoreFrmControllerService as ReturnstoreFrmControllerService1 } from '../../services/returnstore_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethodTK1'
})
export class rootviewmodelmymethodTK1Handler extends CommandHandler {
    constructor(
        public _ReturnstoreFrmControllerService1: ReturnstoreFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethodTK', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._ReturnstoreFrmControllerService1, 'mymethodTK', args, context);
        });

    }
}