
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GCJMHQYGSGLFormFrmControllerService as GCJMHQYGSGLFormFrmControllerService1 } from '../../services/gcjmhqygsglform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod2'
})
export class rootviewmodelmymethod2Handler extends CommandHandler {
    constructor(
        public _GCJMHQYGSGLFormFrmControllerService1: GCJMHQYGSGLFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._GCJMHQYGSGLFormFrmControllerService1, 'mymethod', args, context);
        });

    }
}