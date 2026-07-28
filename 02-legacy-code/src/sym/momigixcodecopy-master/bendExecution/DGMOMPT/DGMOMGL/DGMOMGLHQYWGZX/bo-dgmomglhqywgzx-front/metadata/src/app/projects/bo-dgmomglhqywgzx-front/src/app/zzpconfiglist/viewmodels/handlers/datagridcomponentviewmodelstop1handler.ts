
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ZZPConfiglistFrmControllerService as ZZPConfiglistFrmControllerService1 } from '../../services/zzpconfiglist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridcomponentviewmodelstop1'
})
export class datagridcomponentviewmodelstop1Handler extends CommandHandler {
    constructor(
        public _ZZPConfiglistFrmControllerService1: ZZPConfiglistFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('stop', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainIds}'
                    ];
            return this.invoke(this._ZZPConfiglistFrmControllerService1, 'stop', args, context);
        });

    }
}