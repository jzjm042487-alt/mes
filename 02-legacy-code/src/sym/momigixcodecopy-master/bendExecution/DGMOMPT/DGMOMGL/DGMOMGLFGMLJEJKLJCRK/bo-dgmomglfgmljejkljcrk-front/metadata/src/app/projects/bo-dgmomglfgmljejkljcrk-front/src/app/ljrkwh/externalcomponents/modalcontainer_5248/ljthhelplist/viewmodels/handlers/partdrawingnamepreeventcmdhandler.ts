
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJTHHelpListFrmControllerService as LJTHHelpListFrmControllerService1 } from '../../services/ljthhelplist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'partDrawingNamePreEventCmd'
})
export class Modalcontainer5248ljthhelplistpartDrawingNamePreEventCmdHandler extends CommandHandler {
    constructor(
        public _LJTHHelpListFrmControllerService1: LJTHHelpListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('partDrawingNamePreEventCmd', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJTHHelpListFrmControllerService1, 'partDrawingNamePreEventCmd', args, context);
        });

    }
}