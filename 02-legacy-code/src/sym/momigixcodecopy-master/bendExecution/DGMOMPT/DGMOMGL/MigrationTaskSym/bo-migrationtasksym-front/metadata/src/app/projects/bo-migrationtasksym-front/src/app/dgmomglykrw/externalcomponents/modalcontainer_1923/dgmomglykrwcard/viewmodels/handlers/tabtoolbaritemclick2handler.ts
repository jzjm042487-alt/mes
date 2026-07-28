
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLYKRWCardFrmControllerService as DGMOMGLYKRWCardFrmControllerService1 } from '../../services/dgmomglykrwcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'tabToolbarItemClick2'
})
export class Modalcontainer1923dgmomglykrwcardtabToolbarItemClick2Handler extends CommandHandler {
    constructor(
        public _DGMOMGLYKRWCardFrmControllerService1: DGMOMGLYKRWCardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('tabToolbarItemClick2', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/scfs}'
                    ];
            return this.invoke(this._DGMOMGLYKRWCardFrmControllerService1, 'tabToolbarItemClick2', args, context);
        });

    }
}