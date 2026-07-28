
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PDZXListFrmControllerService as PDZXListFrmControllerService1 } from '../../services/pdzxlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridTableopen1'
})
export class datagridTableopen1Handler extends CommandHandler {
    constructor(
        public _PDZXListFrmControllerService1: PDZXListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('tableopen', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}'
                    ];
            return this.invoke(this._PDZXListFrmControllerService1, 'tableopen', args, context);
        });

    }
}