
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMBZGLGLYHFormFrmActEmployeeCmpService as DGMOMGLSYMBZGLGLYHFormFrmActEmployeeCmpService1 } from '../../services/dgmomglsymbzglglyhform_frm_actemployeecmp';

@Injectable()
@NgCommandHandler({
    commandName: 'multiselectcomponentviewmodelinitSelectids2'
})
export class Modalcontainer5343dgmomglsymbzglglyhformmultiselectcomponentviewmodelinitSelectids2Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMBZGLGLYHFormFrmActEmployeeCmpService1: DGMOMGLSYMBZGLGLYHFormFrmActEmployeeCmpService1
    ) {
        super();
    }

    schedule() {
        this.addTask('initSelectids', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLSYMBZGLGLYHFormFrmActEmployeeCmpService1, 'initSelectids', args, context);
        });

    }
}