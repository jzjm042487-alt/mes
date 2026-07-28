
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { WTQDFKWH104FrmControllerService as WTQDFKWH104FrmControllerService1 } from '../../services/wtqdfkwh104_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class Modalcontainer8015wtqdfkwh104toolBarItemClickHandler extends CommandHandler {
    constructor(
        public _WTQDFKWH104FrmControllerService1: WTQDFKWH104FrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/rectificationMeasures}', 
                '{COMMAND~/params/handlingSituation}', 
                '{COMMAND~/params/pictureafter}'
                    ];
            return this.invoke(this._WTQDFKWH104FrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}