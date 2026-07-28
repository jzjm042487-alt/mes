
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYZPJTWHFrmControllerService as DGMOMGLHQYZPJTWHFrmControllerService1 } from '../../services/dgmomglhqyzpjtwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodeluploadHeadImage1'
})
export class Modalcontainer0638dgmomglhqyzpjtwhbasicformviewmodeluploadHeadImage1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYZPJTWHFrmControllerService1: DGMOMGLHQYZPJTWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('uploadHeadImage', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYZPJTWHFrmControllerService1, 'uploadHeadImage', args, context);
        });

    }
}