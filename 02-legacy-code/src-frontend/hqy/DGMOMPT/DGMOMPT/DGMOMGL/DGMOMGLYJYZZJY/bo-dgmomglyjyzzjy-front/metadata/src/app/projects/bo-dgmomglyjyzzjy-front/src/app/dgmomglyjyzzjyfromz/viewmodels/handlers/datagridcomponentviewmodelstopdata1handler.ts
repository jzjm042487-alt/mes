
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLYJYZZJYFromZFrmControllerService as DGMOMGLYJYZZJYFromZFrmControllerService1 } from '../../services/dgmomglyjyzzjyfromz_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridcomponentviewmodelstopdata1'
})
export class datagridcomponentviewmodelstopdata1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLYJYZZJYFromZFrmControllerService1: DGMOMGLYJYZZJYFromZFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('stopdata', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLYJYZZJYFromZFrmControllerService1, 'stopdata', args, context);
        });

    }
}