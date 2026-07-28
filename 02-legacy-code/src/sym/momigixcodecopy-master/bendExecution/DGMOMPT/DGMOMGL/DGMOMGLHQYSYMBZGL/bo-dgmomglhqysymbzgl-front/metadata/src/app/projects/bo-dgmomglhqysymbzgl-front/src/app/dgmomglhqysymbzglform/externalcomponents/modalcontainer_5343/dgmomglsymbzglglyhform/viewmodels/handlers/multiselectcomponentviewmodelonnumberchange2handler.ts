
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMBZGLGLYHFormFrmDGMOMGLSYMBZGLGLYHFormFrmControllerService3Service as DGMOMGLSYMBZGLGLYHFormFrmDGMOMGLSYMBZGLGLYHFormFrmControllerService3Service1 } from '../../services/dgmomglsymbzglglyhform_frm_dgmomglsymbzglglyhformfrmcontrollerservice3';

@Injectable()
@NgCommandHandler({
    commandName: 'multiselectcomponentviewmodelonNumberChange2'
})
export class Modalcontainer5343dgmomglsymbzglglyhformmultiselectcomponentviewmodelonNumberChange2Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMBZGLGLYHFormFrmDGMOMGLSYMBZGLGLYHFormFrmControllerService3Service1: DGMOMGLSYMBZGLGLYHFormFrmDGMOMGLSYMBZGLGLYHFormFrmControllerService3Service1
    ) {
        super();
    }

    schedule() {
        this.addTask('onNumberChange', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLSYMBZGLGLYHFormFrmDGMOMGLSYMBZGLGLYHFormFrmControllerService3Service1, 'onNumberChange', args, context);
        });

    }
}