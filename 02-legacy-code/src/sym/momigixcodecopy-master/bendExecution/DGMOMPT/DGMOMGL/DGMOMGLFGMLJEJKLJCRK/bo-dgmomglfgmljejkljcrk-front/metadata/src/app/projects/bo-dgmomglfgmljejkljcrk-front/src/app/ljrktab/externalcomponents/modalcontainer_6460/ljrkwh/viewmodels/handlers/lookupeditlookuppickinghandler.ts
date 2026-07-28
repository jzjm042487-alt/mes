
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'lookupEditLookupPicking'
})
export class Modalcontainer6460ljrkwhlookupEditLookupPickingHandler extends CommandHandler {
    constructor(
        public _LJRKWHFrmControllerService1: LJRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('lookupEditLookupPicking', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/componentdrawing}'
                    ];
            return this.invoke(this._LJRKWHFrmControllerService1, 'lookupEditLookupPicking', args, context);
        });

    }
}