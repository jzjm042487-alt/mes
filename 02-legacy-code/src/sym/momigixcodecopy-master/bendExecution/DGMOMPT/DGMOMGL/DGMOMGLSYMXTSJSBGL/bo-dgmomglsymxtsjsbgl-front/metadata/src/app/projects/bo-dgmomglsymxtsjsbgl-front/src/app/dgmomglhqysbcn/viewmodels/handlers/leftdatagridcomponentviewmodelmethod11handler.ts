
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQySBCNFrmControllerService as DGMOMGLHQySBCNFrmControllerService1 } from '../../services/dgmomglhqysbcn_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'leftdatagridcomponentviewmodelmethod11'
})
export class leftdatagridcomponentviewmodelmethod11Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQySBCNFrmControllerService1: DGMOMGLHQySBCNFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('method1', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/methods}'
                    ];
            return this.invoke(this._DGMOMGLHQySBCNFrmControllerService1, 'method1', args, context);
        });

    }
}