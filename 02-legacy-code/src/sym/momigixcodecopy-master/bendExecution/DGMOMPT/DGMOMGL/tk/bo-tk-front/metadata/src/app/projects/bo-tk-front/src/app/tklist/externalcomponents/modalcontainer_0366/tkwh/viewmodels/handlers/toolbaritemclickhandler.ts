
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { TKWHFrmControllerService as TKWHFrmControllerService1 } from '../../services/tkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class Modalcontainer0366tkwhtoolBarItemClickHandler extends CommandHandler {
    constructor(
        public _TKWHFrmControllerService1: TKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/topicType}'
                    ];
            return this.invoke(this._TKWHFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}