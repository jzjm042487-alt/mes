
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLYKRWCardFrmControllerService as DGMOMGLYKRWCardFrmControllerService1 } from '../../services/dgmomglykrwcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class Modalcontainer1923dgmomglykrwcardrootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLYKRWCardFrmControllerService1: DGMOMGLYKRWCardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ckid}', 
                '{COMMAND~/params/mainid}', 
                '{COMMAND~/params/scfs}'
                    ];
            return this.invoke(this._DGMOMGLYKRWCardFrmControllerService1, 'mysave', args, context);
        });

    }
}