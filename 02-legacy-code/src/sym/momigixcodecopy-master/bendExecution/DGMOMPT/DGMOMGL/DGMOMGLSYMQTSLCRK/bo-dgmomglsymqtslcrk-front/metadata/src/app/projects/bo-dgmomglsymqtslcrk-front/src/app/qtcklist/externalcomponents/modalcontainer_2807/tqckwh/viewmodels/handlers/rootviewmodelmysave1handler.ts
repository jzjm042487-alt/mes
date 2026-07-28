
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { TQCKWHFrmControllerService as TQCKWHFrmControllerService1 } from '../../services/tqckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class Modalcontainer2807tqckwhrootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _TQCKWHFrmControllerService1: TQCKWHFrmControllerService1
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
            return this.invoke(this._TQCKWHFrmControllerService1, 'mysave', args, context);
        });

    }
}