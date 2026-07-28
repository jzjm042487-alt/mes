
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMHJGLFrmControllerService as DGMOMGLSYMHJGLFrmControllerService1 } from '../../services/dgmomglsymhjgl_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'dataGridOnSelectionChange'
})
export class dataGridOnSelectionChangeHandler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMHJGLFrmControllerService1: DGMOMGLSYMHJGLFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('dataGridOnSelectionChange', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/momWarehouseId}'
                    ];
            return this.invoke(this._DGMOMGLSYMHJGLFrmControllerService1, 'dataGridOnSelectionChange', args, context);
        });

    }
}