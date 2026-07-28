
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQySBCNFrmControllerService as DGMOMGLHQySBCNFrmControllerService1 } from '../../services/dgmomglsympdrw_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridcomponentviewmodeltableopen1'
})
export class datagridcomponentviewmodeltableopen1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQySBCNFrmControllerService1: DGMOMGLHQySBCNFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('tableopen', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}'
                    ];
            return this.invoke(this._DGMOMGLHQySBCNFrmControllerService1, 'tableopen', args, context);
        });

    }
}