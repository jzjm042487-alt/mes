
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQySBCNFrmControllerService as DGMOMGLHQySBCNFrmControllerService1 } from '../../services/dgmomglsympdrw_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridPassthrough1'
})
export class datagridPassthrough1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQySBCNFrmControllerService1: DGMOMGLHQySBCNFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('passthrough', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/status}', 
                '{COMMAND~/params/val}'
                    ];
            return this.invoke(this._DGMOMGLHQySBCNFrmControllerService1, 'passthrough', args, context);
        });

    }
}