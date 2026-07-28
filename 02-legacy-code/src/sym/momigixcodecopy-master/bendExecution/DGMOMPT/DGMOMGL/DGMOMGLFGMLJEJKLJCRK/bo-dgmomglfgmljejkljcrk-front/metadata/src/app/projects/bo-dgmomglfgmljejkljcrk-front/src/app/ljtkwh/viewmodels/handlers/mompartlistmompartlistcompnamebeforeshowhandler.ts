
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJTKWHFrmControllerService as LJTKWHFrmControllerService1 } from '../../services/ljtkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momPartListMomPartListCompNameBeforeShow'
})
export class momPartListMomPartListCompNameBeforeShowHandler extends CommandHandler {
    constructor(
        public _LJTKWHFrmControllerService1: LJTKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momPartListMomPartListCompNameBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/planid}', 
                '{COMMAND~/params/momstoreid}'
                    ];
            return this.invoke(this._LJTKWHFrmControllerService1, 'momPartListMomPartListCompNameBeforeShow', args, context);
        });

    }
}