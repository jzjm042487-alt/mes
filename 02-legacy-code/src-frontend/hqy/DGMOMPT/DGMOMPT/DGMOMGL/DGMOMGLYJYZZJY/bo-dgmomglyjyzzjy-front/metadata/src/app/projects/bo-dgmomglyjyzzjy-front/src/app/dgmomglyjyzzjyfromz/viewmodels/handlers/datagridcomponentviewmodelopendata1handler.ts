
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLYJYZZJYFromZFrmControllerService as DGMOMGLYJYZZJYFromZFrmControllerService1 } from '../../services/dgmomglyjyzzjyfromz_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridcomponentviewmodelopendata1'
})
export class datagridcomponentviewmodelopendata1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLYJYZZJYFromZFrmControllerService1: DGMOMGLYJYZZJYFromZFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('opendata', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLYJYZZJYFromZFrmControllerService1, 'opendata', args, context);
        });

    }
}