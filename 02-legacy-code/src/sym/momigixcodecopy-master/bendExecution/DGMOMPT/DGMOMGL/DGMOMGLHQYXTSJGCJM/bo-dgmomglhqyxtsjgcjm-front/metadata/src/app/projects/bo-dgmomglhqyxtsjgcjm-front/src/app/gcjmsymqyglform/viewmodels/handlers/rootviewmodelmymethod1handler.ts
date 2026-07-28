
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GCJMSYMQYGLFormFrmControllerService as GCJMSYMQYGLFormFrmControllerService1 } from '../../services/gcjmsymqyglform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod1'
})
export class rootviewmodelmymethod1Handler extends CommandHandler {
    constructor(
        public _GCJMSYMQYGLFormFrmControllerService1: GCJMSYMQYGLFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._GCJMSYMQYGLFormFrmControllerService1, 'mymethod', args, context);
        });

    }
}