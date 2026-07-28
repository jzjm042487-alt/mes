
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { WeldMateSubstitutFrmControllerService as WeldMateSubstitutFrmControllerService1 } from '../../services/weldmatesubstitut_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyDelete1'
})
export class rootviewmodelmyDelete1Handler extends CommandHandler {
    constructor(
        public _WeldMateSubstitutFrmControllerService1: WeldMateSubstitutFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myDelete', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._WeldMateSubstitutFrmControllerService1, 'myDelete', args, context);
        });

    }
}