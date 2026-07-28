
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class rootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _LJRKWHFrmControllerService1: LJRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainid}'
                    ];
            return this.invoke(this._LJRKWHFrmControllerService1, 'mysave', args, context);
        });

    }
}