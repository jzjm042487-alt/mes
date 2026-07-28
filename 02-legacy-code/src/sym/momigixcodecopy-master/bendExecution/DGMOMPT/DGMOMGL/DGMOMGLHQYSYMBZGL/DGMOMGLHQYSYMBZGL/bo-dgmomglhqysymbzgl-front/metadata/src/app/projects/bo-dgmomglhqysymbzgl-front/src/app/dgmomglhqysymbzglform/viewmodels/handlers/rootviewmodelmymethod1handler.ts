
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYSYMBZGLFormFrmControllerService as DGMOMGLHQYSYMBZGLFormFrmControllerService1 } from '../../services/dgmomglhqysymbzglform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod1'
})
export class rootviewmodelmymethod1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYSYMBZGLFormFrmControllerService1: DGMOMGLHQYSYMBZGLFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}', 
                '{COMMAND~/params/component}', 
                '{COMMAND~/params/dataGrid}'
                    ];
            return this.invoke(this._DGMOMGLHQYSYMBZGLFormFrmControllerService1, 'mymethod', args, context);
        });

    }
}