
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMXTSJSBTZCarfFormFrmControllerService as DGMOMGLSYMXTSJSBTZCarfFormFrmControllerService1 } from '../../services/dgmomglsymxtsjsbtzcarfform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelbeforeSave1'
})
export class rootviewmodelbeforeSave1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMXTSJSBTZCarfFormFrmControllerService1: DGMOMGLSYMXTSJSBTZCarfFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('beforeSave', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/str}', 
                '{COMMAND~/params/str2}'
                    ];
            return this.invoke(this._DGMOMGLSYMXTSJSBTZCarfFormFrmControllerService1, 'beforeSave', args, context);
        });

    }
}