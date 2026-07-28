
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GCJMHQYJDGLFrmControllerService as GCJMHQYJDGLFrmControllerService1 } from '../../services/gcjmhqyjdgl_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod1'
})
export class rootviewmodelmymethod1Handler extends CommandHandler {
    constructor(
        public _GCJMHQYJDGLFrmControllerService1: GCJMHQYJDGLFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._GCJMHQYJDGLFrmControllerService1, 'mymethod', args, context);
        });

    }
}