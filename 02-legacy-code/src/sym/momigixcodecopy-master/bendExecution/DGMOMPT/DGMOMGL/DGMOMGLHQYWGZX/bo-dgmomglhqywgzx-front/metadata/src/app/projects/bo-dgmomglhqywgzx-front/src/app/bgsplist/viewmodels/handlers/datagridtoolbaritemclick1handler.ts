
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BGSPListFrmControllerService as BGSPListFrmControllerService1 } from '../../services/bgsplist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridToolBarItemClick1'
})
export class datagridToolBarItemClick1Handler extends CommandHandler {
    constructor(
        public _BGSPListFrmControllerService1: BGSPListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/fornname}', 
                '{COMMAND~/params/gh}', 
                '{COMMAND~/params/bjh}', 
                '{COMMAND~/params/ljth}'
                    ];
            return this.invoke(this._BGSPListFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}