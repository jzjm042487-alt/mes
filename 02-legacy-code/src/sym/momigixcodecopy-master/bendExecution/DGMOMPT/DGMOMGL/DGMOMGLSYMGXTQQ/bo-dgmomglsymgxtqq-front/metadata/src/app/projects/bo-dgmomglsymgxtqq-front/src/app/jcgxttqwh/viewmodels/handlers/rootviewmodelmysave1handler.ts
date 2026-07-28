
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { JCGXTTQWHFrmControllerService as JCGXTTQWHFrmControllerService1 } from '../../services/jcgxttqwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class rootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _JCGXTTQWHFrmControllerService1: JCGXTTQWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._JCGXTTQWHFrmControllerService1, 'mysave', args, context);
        });

    }
}