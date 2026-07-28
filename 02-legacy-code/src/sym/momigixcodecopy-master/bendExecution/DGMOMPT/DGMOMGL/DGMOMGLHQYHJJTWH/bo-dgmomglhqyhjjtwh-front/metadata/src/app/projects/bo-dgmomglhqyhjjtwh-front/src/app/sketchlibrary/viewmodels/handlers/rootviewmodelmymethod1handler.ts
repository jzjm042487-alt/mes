
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { SketchLibraryFrmControllerService as SketchLibraryFrmControllerService1 } from '../../services/sketchlibrary_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod1'
})
export class rootviewmodelmymethod1Handler extends CommandHandler {
    constructor(
        public _SketchLibraryFrmControllerService1: SketchLibraryFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._SketchLibraryFrmControllerService1, 'mymethod', args, context);
        });

    }
}