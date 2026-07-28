
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { SketchLibraryWHFrmControllerService as SketchLibraryWHFrmControllerService1 } from '../../services/sketchlibrarywh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodeluploadHeadImage1'
})
export class Modalcontainer8872sketchlibrarywhbasicformviewmodeluploadHeadImage1Handler extends CommandHandler {
    constructor(
        public _SketchLibraryWHFrmControllerService1: SketchLibraryWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('uploadHeadImage', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._SketchLibraryWHFrmControllerService1, 'uploadHeadImage', args, context);
        });

    }
}