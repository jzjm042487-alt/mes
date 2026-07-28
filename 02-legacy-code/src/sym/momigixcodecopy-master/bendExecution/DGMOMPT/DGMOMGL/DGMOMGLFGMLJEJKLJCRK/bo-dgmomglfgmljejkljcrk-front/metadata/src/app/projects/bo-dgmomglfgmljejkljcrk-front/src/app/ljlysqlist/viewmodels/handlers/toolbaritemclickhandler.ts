
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJLYSQLISTFrmControllerService as LJLYSQLISTFrmControllerService1 } from '../../services/ljlysqlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class toolBarItemClickHandler extends CommandHandler {
    constructor(
        public _LJLYSQLISTFrmControllerService1: LJLYSQLISTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJLYSQLISTFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}