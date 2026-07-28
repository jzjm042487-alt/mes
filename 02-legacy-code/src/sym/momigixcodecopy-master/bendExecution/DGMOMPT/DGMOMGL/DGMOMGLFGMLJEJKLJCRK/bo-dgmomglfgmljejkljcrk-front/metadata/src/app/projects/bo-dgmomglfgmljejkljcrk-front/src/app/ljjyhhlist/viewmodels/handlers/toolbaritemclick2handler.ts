
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJJYHHLISTFrmControllerService as LJJYHHLISTFrmControllerService1 } from '../../services/ljjyhhlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick2'
})
export class toolBarItemClick2Handler extends CommandHandler {
    constructor(
        public _LJJYHHLISTFrmControllerService1: LJJYHHLISTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJJYHHLISTFrmControllerService1, 'toolBarItemClick2', args, context);
        });

    }
}