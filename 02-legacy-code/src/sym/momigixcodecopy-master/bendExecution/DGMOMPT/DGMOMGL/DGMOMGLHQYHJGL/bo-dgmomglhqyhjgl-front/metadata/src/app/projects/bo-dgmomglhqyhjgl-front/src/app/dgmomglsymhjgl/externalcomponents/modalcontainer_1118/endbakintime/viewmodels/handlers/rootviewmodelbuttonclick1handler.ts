
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { EndbakinTimeFrmControllerService as EndbakinTimeFrmControllerService1 } from '../../services/endbakintime_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelbuttonClick1'
})
export class Modalcontainer1118endbakintimerootviewmodelbuttonClick1Handler extends CommandHandler {
    constructor(
        public _EndbakinTimeFrmControllerService1: EndbakinTimeFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('buttonClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/endTime}', 
                '{COMMAND~/params/arrtime}', 
                '{COMMAND~/params/reachTempTime}', 
                '{COMMAND~/params/actualMaxTemp}', 
                '{COMMAND~/params/actualMinTemp}'
                    ];
            return this.invoke(this._EndbakinTimeFrmControllerService1, 'buttonClick', args, context);
        });

    }
}