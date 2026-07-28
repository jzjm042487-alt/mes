
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYYDDZBListFrmControllerService as DGMOMGLHQYYDDZBListFrmControllerService1 } from '../../services/dgmomglhqyyddzblist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momMcscz1FieldValueChanged'
})
export class momMcscz1FieldValueChangedHandler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYYDDZBListFrmControllerService1: DGMOMGLHQYYDDZBListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momMcscz1FieldValueChanged', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/hb}', 
                '{COMMAND~/params/hbhcd}'
                    ];
            return this.invoke(this._DGMOMGLHQYYDDZBListFrmControllerService1, 'momMcscz1FieldValueChanged', args, context);
        });

    }
}