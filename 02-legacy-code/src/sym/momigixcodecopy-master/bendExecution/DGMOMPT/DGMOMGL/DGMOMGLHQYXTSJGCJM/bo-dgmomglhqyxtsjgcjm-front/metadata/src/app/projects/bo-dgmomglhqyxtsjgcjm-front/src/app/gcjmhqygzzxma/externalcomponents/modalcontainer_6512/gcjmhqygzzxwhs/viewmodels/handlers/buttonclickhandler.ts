
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GCJMhqyGZZXWHsFrmControllerService as GCJMhqyGZZXWHsFrmControllerService1 } from '../../services/gcjmhqygzzxwhs_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'buttonClick'
})
export class Modalcontainer6512gcjmhqygzzxwhsbuttonClickHandler extends CommandHandler {
    constructor(
        public _GCJMhqyGZZXWHsFrmControllerService1: GCJMhqyGZZXWHsFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('buttonClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainId}'
                    ];
            return this.invoke(this._GCJMhqyGZZXWHsFrmControllerService1, 'buttonClick', args, context);
        });

    }
}