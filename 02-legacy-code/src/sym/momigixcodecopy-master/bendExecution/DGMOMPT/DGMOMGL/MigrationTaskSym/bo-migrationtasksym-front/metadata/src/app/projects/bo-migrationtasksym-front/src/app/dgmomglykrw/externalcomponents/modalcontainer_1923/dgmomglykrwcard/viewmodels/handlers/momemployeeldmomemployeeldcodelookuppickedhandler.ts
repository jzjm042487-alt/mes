
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLYKRWCardFrmControllerService as DGMOMGLYKRWCardFrmControllerService1 } from '../../services/dgmomglykrwcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momEmployeeldMomEmployeeldCodeLookupPicked'
})
export class Modalcontainer1923dgmomglykrwcardmomEmployeeldMomEmployeeldCodeLookupPickedHandler extends CommandHandler {
    constructor(
        public _DGMOMGLYKRWCardFrmControllerService1: DGMOMGLYKRWCardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momEmployeeldMomEmployeeldCodeLookupPicked', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLYKRWCardFrmControllerService1, 'momEmployeeldMomEmployeeldCodeLookupPicked', args, context);
        });

    }
}