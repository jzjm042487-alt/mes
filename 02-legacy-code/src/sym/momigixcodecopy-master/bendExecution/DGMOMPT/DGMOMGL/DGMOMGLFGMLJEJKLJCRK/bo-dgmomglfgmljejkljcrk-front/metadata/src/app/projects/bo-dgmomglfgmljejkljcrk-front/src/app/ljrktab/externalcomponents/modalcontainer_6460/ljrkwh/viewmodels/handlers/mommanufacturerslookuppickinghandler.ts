
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momManufacturersLookupPicking'
})
export class Modalcontainer6460ljrkwhmomManufacturersLookupPickingHandler extends CommandHandler {
    constructor(
        public _LJRKWHFrmControllerService1: LJRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momManufacturersLookupPicking', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ckId}'
                    ];
            return this.invoke(this._LJRKWHFrmControllerService1, 'momManufacturersLookupPicking', args, context);
        });

    }
}