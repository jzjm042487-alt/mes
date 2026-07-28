
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { QTHCRKWHFrmControllerService as QTHCRKWHFrmControllerService1 } from '../../services/qthcrkwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class Modalcontainer2114qthcrkwhrootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _QTHCRKWHFrmControllerService1: QTHCRKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainid}', 
                '{COMMAND~/params/ckid}', 
                '{COMMAND~/params/ckName}', 
                '{COMMAND~/params/momApplicant}', 
                '{COMMAND~/params/bzId}', 
                '{COMMAND~/params/notes}', 
                '{COMMAND~/params/djsj}', 
                '{COMMAND~/params/djlx}'
                    ];
            return this.invoke(this._QTHCRKWHFrmControllerService1, 'mysave', args, context);
        });

    }
}