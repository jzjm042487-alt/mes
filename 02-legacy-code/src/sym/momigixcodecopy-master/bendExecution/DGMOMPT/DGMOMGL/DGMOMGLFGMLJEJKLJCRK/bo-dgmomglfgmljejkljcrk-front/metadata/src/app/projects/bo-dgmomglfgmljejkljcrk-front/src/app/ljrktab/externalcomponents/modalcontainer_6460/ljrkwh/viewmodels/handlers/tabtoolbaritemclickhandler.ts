
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'tabToolbarItemClick'
})
export class Modalcontainer6460ljrkwhtabToolbarItemClickHandler extends CommandHandler {
    constructor(
        public _LJRKWHFrmControllerService1: LJRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('tabToolbarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJRKWHFrmControllerService1, 'tabToolbarItemClick', args, context);
        });

    }
}