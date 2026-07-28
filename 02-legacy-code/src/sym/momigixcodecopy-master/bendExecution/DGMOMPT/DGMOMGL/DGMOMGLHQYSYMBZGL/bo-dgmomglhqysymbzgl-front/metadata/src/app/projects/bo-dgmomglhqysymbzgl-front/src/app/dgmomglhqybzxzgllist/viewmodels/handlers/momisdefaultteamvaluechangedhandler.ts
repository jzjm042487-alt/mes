
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYBZXZGLListFrmControllerService as DGMOMGLHQYBZXZGLListFrmControllerService1 } from '../../services/dgmomglhqybzxzgllist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momIsDefaultTeamValueChanged'
})
export class momIsDefaultTeamValueChangedHandler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYBZXZGLListFrmControllerService1: DGMOMGLHQYBZXZGLListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momIsDefaultTeamValueChanged', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}'
                    ];
            return this.invoke(this._DGMOMGLHQYBZXZGLListFrmControllerService1, 'momIsDefaultTeamValueChanged', args, context);
        });

    }
}