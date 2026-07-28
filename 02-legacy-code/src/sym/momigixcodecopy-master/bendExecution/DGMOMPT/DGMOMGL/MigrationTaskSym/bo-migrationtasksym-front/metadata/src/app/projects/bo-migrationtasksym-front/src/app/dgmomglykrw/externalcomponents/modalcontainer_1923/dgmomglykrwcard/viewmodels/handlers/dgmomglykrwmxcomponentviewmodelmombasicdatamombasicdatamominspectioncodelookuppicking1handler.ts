
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLYKRWCardFrmControllerService as DGMOMGLYKRWCardFrmControllerService1 } from '../../services/dgmomglykrwcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'dgmomglykrwmxcomponentviewmodelmomBasicDataMomBasicDataMomInspectionCodeLookupPicking1'
})
export class Modalcontainer1923dgmomglykrwcarddgmomglykrwmxcomponentviewmodelmomBasicDataMomBasicDataMomInspectionCodeLookupPicking1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLYKRWCardFrmControllerService1: DGMOMGLYKRWCardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momBasicDataMomBasicDataMomInspectionCodeLookupPicking', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/materialcode}'
                    ];
            return this.invoke(this._DGMOMGLYKRWCardFrmControllerService1, 'momBasicDataMomBasicDataMomInspectionCodeLookupPicking', args, context);
        });

    }
}