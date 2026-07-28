
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJTHHelpListFrmControllerService as LJTHHelpListFrmControllerService1 } from '../../services/ljthhelplist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridcomponentviewmodelinit22'
})
export class Modalcontainer8700ljthhelplistdatagridcomponentviewmodelinit22Handler extends CommandHandler {
    constructor(
        public _LJTHHelpListFrmControllerService1: LJTHHelpListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('init2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJTHHelpListFrmControllerService1, 'init2', args, context);
        });

    }
}