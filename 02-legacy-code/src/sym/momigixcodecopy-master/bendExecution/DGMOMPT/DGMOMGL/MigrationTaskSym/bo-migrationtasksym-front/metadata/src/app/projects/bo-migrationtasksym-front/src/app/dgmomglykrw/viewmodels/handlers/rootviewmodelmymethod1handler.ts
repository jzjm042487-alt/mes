
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLYKRWFrmControllerService as DGMOMGLYKRWFrmControllerService1 } from '../../services/dgmomglykrw_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod1'
})
export class rootviewmodelmymethod1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLYKRWFrmControllerService1: DGMOMGLYKRWFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DGMOMGLYKRWFrmControllerService1, 'mymethod', args, context);
        });

    }
}