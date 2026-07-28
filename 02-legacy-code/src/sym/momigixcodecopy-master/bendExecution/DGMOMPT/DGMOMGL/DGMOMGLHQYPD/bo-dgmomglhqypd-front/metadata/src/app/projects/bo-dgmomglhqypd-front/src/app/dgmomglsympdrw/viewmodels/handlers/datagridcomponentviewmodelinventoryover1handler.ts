
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQySBCNFrmControllerService as DGMOMGLHQySBCNFrmControllerService1 } from '../../services/dgmomglsympdrw_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridcomponentviewmodelinventoryover1'
})
export class datagridcomponentviewmodelinventoryover1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQySBCNFrmControllerService1: DGMOMGLHQySBCNFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('inventoryover', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/status}', 
                '{COMMAND~/params/val}'
                    ];
            return this.invoke(this._DGMOMGLHQySBCNFrmControllerService1, 'inventoryover', args, context);
        });

    }
}