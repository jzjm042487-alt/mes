
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJPDMXListFrmControllerService as LJPDMXListFrmControllerService1 } from '../../services/ljpdmxlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class Modalcontainer2550ljpdmxlisttoolBarItemClickHandler extends CommandHandler {
    constructor(
        public _LJPDMXListFrmControllerService1: LJPDMXListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJPDMXListFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}