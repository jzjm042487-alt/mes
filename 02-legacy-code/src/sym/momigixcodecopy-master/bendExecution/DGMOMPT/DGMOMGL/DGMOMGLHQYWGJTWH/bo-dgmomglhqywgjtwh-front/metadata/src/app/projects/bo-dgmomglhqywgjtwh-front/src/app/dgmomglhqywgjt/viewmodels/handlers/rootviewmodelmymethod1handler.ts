
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYWGJTFrmControllerService as DGMOMGLHQYWGJTFrmControllerService1 } from '../../services/dgmomglhqywgjt_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod1'
})
export class rootviewmodelmymethod1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYWGJTFrmControllerService1: DGMOMGLHQYWGJTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DGMOMGLHQYWGJTFrmControllerService1, 'mymethod', args, context);
        });

    }
}