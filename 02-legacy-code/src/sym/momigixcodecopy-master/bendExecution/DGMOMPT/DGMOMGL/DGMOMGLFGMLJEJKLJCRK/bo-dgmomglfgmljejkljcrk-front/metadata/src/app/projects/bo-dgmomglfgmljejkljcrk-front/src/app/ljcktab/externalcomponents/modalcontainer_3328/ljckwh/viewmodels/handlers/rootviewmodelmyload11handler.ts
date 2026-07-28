
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJCKWHFrmControllerService as LJCKWHFrmControllerService1 } from '../../services/ljckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload11'
})
export class Modalcontainer3328ljckwhrootviewmodelmyload11Handler extends CommandHandler {
    constructor(
        public _LJCKWHFrmControllerService1: LJCKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload1', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJCKWHFrmControllerService1, 'myload1', args, context);
        });

    }
}