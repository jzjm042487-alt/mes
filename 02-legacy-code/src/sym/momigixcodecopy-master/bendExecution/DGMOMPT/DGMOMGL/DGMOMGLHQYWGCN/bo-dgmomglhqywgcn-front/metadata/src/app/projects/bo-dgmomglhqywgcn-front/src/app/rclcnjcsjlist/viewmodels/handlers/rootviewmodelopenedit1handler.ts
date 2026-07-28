
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { RclcnjcsjlistFrmControllerService as RclcnjcsjlistFrmControllerService1 } from '../../services/rclcnjcsjlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelopenEdit1'
})
export class rootviewmodelopenEdit1Handler extends CommandHandler {
    constructor(
        public _RclcnjcsjlistFrmControllerService1: RclcnjcsjlistFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('openEdit', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._RclcnjcsjlistFrmControllerService1, 'openEdit', args, context);
        });

    }
}