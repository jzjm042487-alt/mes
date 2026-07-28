
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJPDRWWHFrmControllerService as LJPDRWWHFrmControllerService1 } from '../../services/ljpdrwwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momPartIdBeforeShow'
})
export class Modalcontainer4053ljpdrwwhmomPartIdBeforeShowHandler extends CommandHandler {
    constructor(
        public _LJPDRWWHFrmControllerService1: LJPDRWWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momPartIdBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ckId}', 
                '{COMMAND~/params/kqId}', 
                '{COMMAND~/params/hwId}'
                    ];
            return this.invoke(this._LJPDRWWHFrmControllerService1, 'momPartIdBeforeShow', args, context);
        });

    }
}