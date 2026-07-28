
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { RclcnjcsjcardFrmControllerService as RclcnjcsjcardFrmControllerService1 } from '../../services/rclcnjcsjcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class rootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _RclcnjcsjcardFrmControllerService1: RclcnjcsjcardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._RclcnjcsjcardFrmControllerService1, 'mysave', args, context);
        });

    }
}