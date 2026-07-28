
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { StartbakingTimeFrmControllerService as StartbakingTimeFrmControllerService1 } from '../../services/startbakingtime_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'buttonClick'
})
export class Modalcontainer7138startbakingtimebuttonClickHandler extends CommandHandler {
    constructor(
        public _StartbakingTimeFrmControllerService1: StartbakingTimeFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('buttonClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/startTime}'
                    ];
            return this.invoke(this._StartbakingTimeFrmControllerService1, 'buttonClick', args, context);
        });

    }
}