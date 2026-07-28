
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMXTSJSBTZFormFrmControllerService as DGMOMGLSYMXTSJSBTZFormFrmControllerService1 } from '../../services/dgmomglsymxtsjsbtzform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod2'
})
export class rootviewmodelmymethod2Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMXTSJSBTZFormFrmControllerService1: DGMOMGLSYMXTSJSBTZFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DGMOMGLSYMXTSJSBTZFormFrmControllerService1, 'mymethod', args, context);
        });

    }
}