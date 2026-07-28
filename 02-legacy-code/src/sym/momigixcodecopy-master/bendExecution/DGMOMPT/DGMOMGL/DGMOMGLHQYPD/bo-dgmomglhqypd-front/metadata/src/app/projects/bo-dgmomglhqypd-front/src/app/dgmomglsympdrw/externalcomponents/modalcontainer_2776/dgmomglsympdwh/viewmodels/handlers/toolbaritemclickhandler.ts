
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMPDWHFrmControllerService as DGMOMGLSYMPDWHFrmControllerService1 } from '../../services/dgmomglsympdwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class Modalcontainer2776dgmomglsympdwhtoolBarItemClickHandler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMPDWHFrmControllerService1: DGMOMGLSYMPDWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/wuliao}', 
                '{COMMAND~/params/cangku}', 
                '{COMMAND~/params/kuqu}', 
                '{COMMAND~/params/inventoryMxId}'
                    ];
            return this.invoke(this._DGMOMGLSYMPDWHFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}