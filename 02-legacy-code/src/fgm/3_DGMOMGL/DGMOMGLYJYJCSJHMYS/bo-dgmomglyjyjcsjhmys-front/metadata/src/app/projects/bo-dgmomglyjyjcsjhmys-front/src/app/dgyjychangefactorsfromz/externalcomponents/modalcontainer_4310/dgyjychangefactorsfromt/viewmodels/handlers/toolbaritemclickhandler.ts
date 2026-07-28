
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DgYjyChangeFactorsFromTFrmControllerService as DgYjyChangeFactorsFromTFrmControllerService1 } from '../../services/dgyjychangefactorsfromt_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class Modalcontainer4310dgyjychangefactorsfromttoolBarItemClickHandler extends CommandHandler {
    constructor(
        public _DgYjyChangeFactorsFromTFrmControllerService1: DgYjyChangeFactorsFromTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DgYjyChangeFactorsFromTFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}