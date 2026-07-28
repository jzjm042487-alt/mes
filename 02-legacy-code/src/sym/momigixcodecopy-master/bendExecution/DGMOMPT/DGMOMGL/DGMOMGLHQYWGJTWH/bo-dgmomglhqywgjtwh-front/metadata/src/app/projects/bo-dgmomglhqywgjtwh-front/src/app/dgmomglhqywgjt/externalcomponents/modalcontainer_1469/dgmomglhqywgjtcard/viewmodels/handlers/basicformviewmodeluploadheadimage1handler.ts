
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYWGJTCardFrmControllerService as DGMOMGLHQYWGJTCardFrmControllerService1 } from '../../services/dgmomglhqywgjtcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodeluploadHeadImage1'
})
export class Modalcontainer1469dgmomglhqywgjtcardbasicformviewmodeluploadHeadImage1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYWGJTCardFrmControllerService1: DGMOMGLHQYWGJTCardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('uploadHeadImage', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYWGJTCardFrmControllerService1, 'uploadHeadImage', args, context);
        });

    }
}