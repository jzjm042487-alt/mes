
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYZPJTTKFrmControllerService as DGMOMGLHQYZPJTTKFrmControllerService1 } from '../../services/dgmomglhqyzpjttk_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod1'
})
export class rootviewmodelmymethod1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYZPJTTKFrmControllerService1: DGMOMGLHQYZPJTTKFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._DGMOMGLHQYZPJTTKFrmControllerService1, 'mymethod', args, context);
        });

    }
}