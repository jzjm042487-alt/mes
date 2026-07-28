
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GSGLHqyCardFormFrmControllerService as GSGLHqyCardFormFrmControllerService1 } from '../../services/gsglhqycardform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelsavecreateuser1'
})
export class Modalcontainer9626gsglhqycardformrootviewmodelsavecreateuser1Handler extends CommandHandler {
    constructor(
        public _GSGLHqyCardFormFrmControllerService1: GSGLHqyCardFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('savecreateuser', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/phone}'
                    ];
            return this.invoke(this._GSGLHqyCardFormFrmControllerService1, 'savecreateuser', args, context);
        });

    }
}