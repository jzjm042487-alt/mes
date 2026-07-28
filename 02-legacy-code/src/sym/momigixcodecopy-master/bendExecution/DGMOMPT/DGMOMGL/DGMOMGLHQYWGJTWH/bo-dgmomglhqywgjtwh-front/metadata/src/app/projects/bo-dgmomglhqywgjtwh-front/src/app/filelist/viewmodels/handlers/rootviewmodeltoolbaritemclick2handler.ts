
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { FilelistFrmControllerService as FilelistFrmControllerService1 } from '../../services/filelist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick2'
})
export class rootviewmodeltoolBarItemClick2Handler extends CommandHandler {
    constructor(
        public _FilelistFrmControllerService1: FilelistFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/methods}'
                    ];
            return this.invoke(this._FilelistFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}