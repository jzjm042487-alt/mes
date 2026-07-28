
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'tabToolbarItemClick2'
})
export class Modalcontainer6460ljrkwhtabToolbarItemClick2Handler extends CommandHandler {
    constructor(
        public _LJRKWHFrmControllerService1: LJRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('tabToolbarItemClick2', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}', 
                '{COMMAND~/params/reservoirareaid}'
                    ];
            return this.invoke(this._LJRKWHFrmControllerService1, 'tabToolbarItemClick2', args, context);
        });

    }
}