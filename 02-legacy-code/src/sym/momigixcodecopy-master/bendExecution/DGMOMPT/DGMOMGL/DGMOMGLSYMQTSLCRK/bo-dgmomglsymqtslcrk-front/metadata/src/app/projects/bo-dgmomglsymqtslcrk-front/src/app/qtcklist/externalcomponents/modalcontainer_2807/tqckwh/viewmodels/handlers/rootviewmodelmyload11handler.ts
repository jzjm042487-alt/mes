
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { TQCKWHFrmControllerService as TQCKWHFrmControllerService1 } from '../../services/tqckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload11'
})
export class Modalcontainer2807tqckwhrootviewmodelmyload11Handler extends CommandHandler {
    constructor(
        public _TQCKWHFrmControllerService1: TQCKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload1', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._TQCKWHFrmControllerService1, 'myload1', args, context);
        });

    }
}