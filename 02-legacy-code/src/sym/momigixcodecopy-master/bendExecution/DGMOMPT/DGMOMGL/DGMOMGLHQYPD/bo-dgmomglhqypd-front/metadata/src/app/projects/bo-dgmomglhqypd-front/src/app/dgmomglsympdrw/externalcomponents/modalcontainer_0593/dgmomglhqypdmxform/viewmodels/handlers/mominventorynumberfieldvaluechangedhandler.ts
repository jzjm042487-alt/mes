
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYPDMXFormFrmControllerService as DGMOMGLHQYPDMXFormFrmControllerService1 } from '../../services/dgmomglhqypdmxform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momInventoryNumberFieldValueChanged'
})
export class Modalcontainer0593dgmomglhqypdmxformmomInventoryNumberFieldValueChangedHandler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYPDMXFormFrmControllerService1: DGMOMGLHQYPDMXFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momInventoryNumberFieldValueChanged', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/pdsl}', 
                '{COMMAND~/params/swkc}'
                    ];
            return this.invoke(this._DGMOMGLHQYPDMXFormFrmControllerService1, 'momInventoryNumberFieldValueChanged', args, context);
        });

    }
}