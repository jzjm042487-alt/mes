
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYSYMBZGLFormFrmControllerService as DGMOMGLHQYSYMBZGLFormFrmControllerService1 } from '../../services/dgmomglhqysymbzglform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelisDeletenew21'
})
export class rootviewmodelisDeletenew21Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYSYMBZGLFormFrmControllerService1: DGMOMGLHQYSYMBZGLFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('isDeletenew2', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/sonIds}', 
                '{COMMAND~/params/component}', 
                '{COMMAND~/params/dataGrid}', 
                '{COMMAND~/params/mainId}'
                    ];
            return this.invoke(this._DGMOMGLHQYSYMBZGLFormFrmControllerService1, 'isDeletenew2', args, context);
        });

    }
}