
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMXTSJSBTZFormFrmControllerService as DGMOMGLSYMXTSJSBTZFormFrmControllerService1 } from '../../services/dgmomglsymxtsjsbtzform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelEnableDeactivateClick1'
})
export class rootviewmodelEnableDeactivateClick1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMXTSJSBTZFormFrmControllerService1: DGMOMGLSYMXTSJSBTZFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('EnableDeactivateClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ids}', 
                '{COMMAND~/params/flag}'
                    ];
            return this.invoke(this._DGMOMGLSYMXTSJSBTZFormFrmControllerService1, 'EnableDeactivateClick', args, context);
        });

    }
}