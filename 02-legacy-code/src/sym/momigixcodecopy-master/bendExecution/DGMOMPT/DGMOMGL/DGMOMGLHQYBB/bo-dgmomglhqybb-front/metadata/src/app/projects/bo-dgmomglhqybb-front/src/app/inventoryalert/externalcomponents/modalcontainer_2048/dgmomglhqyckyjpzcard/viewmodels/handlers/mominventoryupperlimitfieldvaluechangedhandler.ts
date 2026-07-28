
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYCKYJPZCardFrmControllerService as DGMOMGLHQYCKYJPZCardFrmControllerService1 } from '../../services/dgmomglhqyckyjpzcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momInventoryUpperLimitFieldValueChanged'
})
export class Modalcontainer2048dgmomglhqyckyjpzcardmomInventoryUpperLimitFieldValueChangedHandler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYCKYJPZCardFrmControllerService1: DGMOMGLHQYCKYJPZCardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momInventoryUpperLimitFieldValueChanged', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/cksxvalue}', 
                '{COMMAND~/params/ckxxvalue}'
                    ];
            return this.invoke(this._DGMOMGLHQYCKYJPZCardFrmControllerService1, 'momInventoryUpperLimitFieldValueChanged', args, context);
        });

    }
}