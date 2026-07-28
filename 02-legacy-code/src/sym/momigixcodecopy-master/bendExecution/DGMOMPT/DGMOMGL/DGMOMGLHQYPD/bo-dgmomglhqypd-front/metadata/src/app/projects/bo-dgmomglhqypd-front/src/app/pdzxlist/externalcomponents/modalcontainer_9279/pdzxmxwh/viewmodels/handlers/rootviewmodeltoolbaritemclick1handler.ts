
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PDZXMXWHFrmControllerService as PDZXMXWHFrmControllerService1 } from '../../services/pdzxmxwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick1'
})
export class Modalcontainer9279pdzxmxwhrootviewmodeltoolBarItemClick1Handler extends CommandHandler {
    constructor(
        public _PDZXMXWHFrmControllerService1: PDZXMXWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainId}'
                    ];
            return this.invoke(this._PDZXMXWHFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}