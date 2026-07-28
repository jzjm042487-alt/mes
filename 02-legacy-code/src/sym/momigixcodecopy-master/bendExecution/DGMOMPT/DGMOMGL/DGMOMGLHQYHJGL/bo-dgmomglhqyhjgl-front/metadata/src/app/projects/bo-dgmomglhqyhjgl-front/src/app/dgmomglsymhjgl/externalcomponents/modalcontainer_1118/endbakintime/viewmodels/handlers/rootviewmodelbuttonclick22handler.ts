
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { EndbakinTimeFrmControllerService as EndbakinTimeFrmControllerService1 } from '../../services/endbakintime_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelbuttonClick22'
})
export class Modalcontainer1118endbakintimerootviewmodelbuttonClick22Handler extends CommandHandler {
    constructor(
        public _EndbakinTimeFrmControllerService1: EndbakinTimeFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('buttonClick2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._EndbakinTimeFrmControllerService1, 'buttonClick2', args, context);
        });

    }
}