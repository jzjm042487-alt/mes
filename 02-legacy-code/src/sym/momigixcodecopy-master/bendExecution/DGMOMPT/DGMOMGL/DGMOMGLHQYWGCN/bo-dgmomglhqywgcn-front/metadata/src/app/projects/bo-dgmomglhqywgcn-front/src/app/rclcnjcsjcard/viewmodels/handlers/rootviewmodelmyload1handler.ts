
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { RclcnjcsjcardFrmControllerService as RclcnjcsjcardFrmControllerService1 } from '../../services/rclcnjcsjcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload1'
})
export class rootviewmodelmyload1Handler extends CommandHandler {
    constructor(
        public _RclcnjcsjcardFrmControllerService1: RclcnjcsjcardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._RclcnjcsjcardFrmControllerService1, 'myload', args, context);
        });

    }
}