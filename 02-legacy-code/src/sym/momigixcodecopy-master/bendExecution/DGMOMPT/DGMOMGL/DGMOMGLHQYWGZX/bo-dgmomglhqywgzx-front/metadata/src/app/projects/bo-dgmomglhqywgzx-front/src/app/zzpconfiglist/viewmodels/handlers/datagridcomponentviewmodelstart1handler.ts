
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ZZPConfiglistFrmControllerService as ZZPConfiglistFrmControllerService1 } from '../../services/zzpconfiglist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridcomponentviewmodelstart1'
})
export class datagridcomponentviewmodelstart1Handler extends CommandHandler {
    constructor(
        public _ZZPConfiglistFrmControllerService1: ZZPConfiglistFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('start', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainIds}'
                    ];
            return this.invoke(this._ZZPConfiglistFrmControllerService1, 'start', args, context);
        });

    }
}