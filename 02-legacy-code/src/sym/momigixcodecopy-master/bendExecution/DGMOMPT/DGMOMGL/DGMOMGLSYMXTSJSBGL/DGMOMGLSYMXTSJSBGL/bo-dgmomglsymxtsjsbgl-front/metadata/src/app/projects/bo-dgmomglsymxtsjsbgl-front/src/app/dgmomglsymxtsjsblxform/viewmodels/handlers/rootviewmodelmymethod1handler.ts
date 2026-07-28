
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMXTSJSBLXFormFrmControllerService as DGMOMGLSYMXTSJSBLXFormFrmControllerService1 } from '../../services/dgmomglsymxtsjsblxform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod1'
})
export class rootviewmodelmymethod1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMXTSJSBLXFormFrmControllerService1: DGMOMGLSYMXTSJSBLXFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DGMOMGLSYMXTSJSBLXFormFrmControllerService1, 'mymethod', args, context);
        });

    }
}