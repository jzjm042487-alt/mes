
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYYDDZBListFrmControllerService as DGMOMGLHQYYDDZBListFrmControllerService1 } from '../../services/dgmomglhqyyddzblist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momMcpjz1FieldValueChanged'
})
export class momMcpjz1FieldValueChangedHandler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYYDDZBListFrmControllerService1: DGMOMGLHQYYDDZBListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momMcpjz1FieldValueChanged', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/pjz1}', 
                '{COMMAND~/params/pjz2}'
                    ];
            return this.invoke(this._DGMOMGLHQYYDDZBListFrmControllerService1, 'momMcpjz1FieldValueChanged', args, context);
        });

    }
}