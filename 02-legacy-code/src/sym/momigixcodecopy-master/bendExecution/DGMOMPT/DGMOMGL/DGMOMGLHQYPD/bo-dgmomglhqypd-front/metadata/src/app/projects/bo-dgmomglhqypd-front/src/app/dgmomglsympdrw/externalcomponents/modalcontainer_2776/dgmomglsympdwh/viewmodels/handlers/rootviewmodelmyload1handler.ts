
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMPDWHFrmControllerService as DGMOMGLSYMPDWHFrmControllerService1 } from '../../services/dgmomglsympdwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload1'
})
export class Modalcontainer2776dgmomglsympdwhrootviewmodelmyload1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMPDWHFrmControllerService1: DGMOMGLSYMPDWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLSYMPDWHFrmControllerService1, 'myload', args, context);
        });

    }
}