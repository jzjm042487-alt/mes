
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { JCGXTTQWHFrmControllerService as JCGXTTQWHFrmControllerService1 } from '../../services/jcgxttqwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload1'
})
export class rootviewmodelmyload1Handler extends CommandHandler {
    constructor(
        public _JCGXTTQWHFrmControllerService1: JCGXTTQWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._JCGXTTQWHFrmControllerService1, 'myload', args, context);
        });

    }
}