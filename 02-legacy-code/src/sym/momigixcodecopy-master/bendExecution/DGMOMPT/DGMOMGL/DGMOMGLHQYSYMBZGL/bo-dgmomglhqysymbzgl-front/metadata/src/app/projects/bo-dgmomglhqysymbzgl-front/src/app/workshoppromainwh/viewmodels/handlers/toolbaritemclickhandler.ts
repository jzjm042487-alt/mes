
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { WorkshopProMainWHFrmControllerService as WorkshopProMainWHFrmControllerService1 } from '../../services/workshoppromainwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class toolBarItemClickHandler extends CommandHandler {
    constructor(
        public _WorkshopProMainWHFrmControllerService1: WorkshopProMainWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._WorkshopProMainWHFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}