
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJRKTABFrmControllerService as LJRKTABFrmControllerService1 } from '../../services/ljrktab_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class toolBarItemClickHandler extends CommandHandler {
    constructor(
        public _LJRKTABFrmControllerService1: LJRKTABFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJRKTABFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}