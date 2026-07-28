
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload11'
})
export class Modalcontainer6460ljrkwhrootviewmodelmyload11Handler extends CommandHandler {
    constructor(
        public _LJRKWHFrmControllerService1: LJRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload1', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJRKWHFrmControllerService1, 'myload1', args, context);
        });

    }
}