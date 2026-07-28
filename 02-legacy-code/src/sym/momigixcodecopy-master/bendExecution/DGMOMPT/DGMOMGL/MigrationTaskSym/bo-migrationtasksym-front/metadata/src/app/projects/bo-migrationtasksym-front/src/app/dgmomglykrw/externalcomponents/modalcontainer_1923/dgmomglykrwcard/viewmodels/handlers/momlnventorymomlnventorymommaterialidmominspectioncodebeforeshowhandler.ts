
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLYKRWCardFrmControllerService as DGMOMGLYKRWCardFrmControllerService1 } from '../../services/dgmomglykrwcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow'
})
export class Modalcontainer1923dgmomglykrwcardmomlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShowHandler extends CommandHandler {
    constructor(
        public _DGMOMGLYKRWCardFrmControllerService1: DGMOMGLYKRWCardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ckid}', 
                '{COMMAND~/params/status}', 
                '{COMMAND~/params/materialId}'
                    ];
            return this.invoke(this._DGMOMGLYKRWCardFrmControllerService1, 'momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow', args, context);
        });

    }
}