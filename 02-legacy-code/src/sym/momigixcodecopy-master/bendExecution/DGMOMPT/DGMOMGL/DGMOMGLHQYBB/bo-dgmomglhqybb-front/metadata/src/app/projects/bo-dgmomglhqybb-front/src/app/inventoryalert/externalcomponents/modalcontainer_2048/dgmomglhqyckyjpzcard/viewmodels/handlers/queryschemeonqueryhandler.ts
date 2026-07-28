
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYCKYJPZCardFrmControllerService as DGMOMGLHQYCKYJPZCardFrmControllerService1 } from '../../services/dgmomglhqyckyjpzcard_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'querySchemeOnQuery'
})
export class Modalcontainer2048dgmomglhqyckyjpzcardquerySchemeOnQueryHandler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYCKYJPZCardFrmControllerService1: DGMOMGLHQYCKYJPZCardFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('querySchemeOnQuery', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYCKYJPZCardFrmControllerService1, 'querySchemeOnQuery', args, context);
        });

    }
}