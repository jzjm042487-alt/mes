
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYHBJHMBListFrmControllerService as DGMOMGLHQYHBJHMBListFrmControllerService1 } from '../../services/dgmomglhqyhbjhmblist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod2'
})
export class Modalcontainer4546dgmomglhqyhbjhmblistrootviewmodelmymethod2Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYHBJHMBListFrmControllerService1: DGMOMGLHQYHBJHMBListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DGMOMGLHQYHBJHMBListFrmControllerService1, 'mymethod', args, context);
        });

    }
}