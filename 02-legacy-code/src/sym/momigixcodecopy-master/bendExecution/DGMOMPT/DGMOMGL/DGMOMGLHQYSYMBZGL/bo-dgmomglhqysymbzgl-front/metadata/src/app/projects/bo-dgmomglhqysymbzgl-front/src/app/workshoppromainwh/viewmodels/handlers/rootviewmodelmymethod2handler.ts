
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { WorkshopProMainWHFrmControllerService as WorkshopProMainWHFrmControllerService1 } from '../../services/workshoppromainwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod2'
})
export class rootviewmodelmymethod2Handler extends CommandHandler {
    constructor(
        public _WorkshopProMainWHFrmControllerService1: WorkshopProMainWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._WorkshopProMainWHFrmControllerService1, 'mymethod', args, context);
        });

    }
}