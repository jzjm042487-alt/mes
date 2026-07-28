
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJPDMXListFrmControllerService as LJPDMXListFrmControllerService1 } from '../../services/ljpdmxlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick2'
})
export class toolBarItemClick2Handler extends CommandHandler {
    constructor(
        public _LJPDMXListFrmControllerService1: LJPDMXListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJPDMXListFrmControllerService1, 'toolBarItemClick2', args, context);
        });

    }
}