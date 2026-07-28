
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMXTSJSBLXFormFrmControllerService as DGMOMGLSYMXTSJSBLXFormFrmControllerService1 } from '../../services/dgmomglsymxtsjsblxform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmydelete1'
})
export class rootviewmodelmydelete1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMXTSJSBLXFormFrmControllerService1: DGMOMGLSYMXTSJSBLXFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mydelete', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DGMOMGLSYMXTSJSBLXFormFrmControllerService1, 'mydelete', args, context);
        });

    }
}