
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { QTHCRKWHFrmControllerService as QTHCRKWHFrmControllerService1 } from '../../services/qthcrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload11'
})
export class Modalcontainer2114qthcrkwhrootviewmodelmyload11Handler extends CommandHandler {
    constructor(
        public _QTHCRKWHFrmControllerService1: QTHCRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload1', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._QTHCRKWHFrmControllerService1, 'myload1', args, context);
        });

    }
}