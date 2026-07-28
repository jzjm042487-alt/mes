
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJPDRWWHFrmControllerService as LJPDRWWHFrmControllerService1 } from '../../services/ljpdrwwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelbuttonClick1'
})
export class Modalcontainer4053ljpdrwwhrootviewmodelbuttonClick1Handler extends CommandHandler {
    constructor(
        public _LJPDRWWHFrmControllerService1: LJPDRWWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('buttonClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/pdCode}', 
                '{COMMAND~/params/ckId}', 
                '{COMMAND~/params/kqId}', 
                '{COMMAND~/params/hwId}', 
                '{COMMAND~/params/partId}', 
                '{COMMAND~/params/ryId}', 
                '{COMMAND~/params/mainId}'
                    ];
            return this.invoke(this._LJPDRWWHFrmControllerService1, 'buttonClick', args, context);
        });

    }
}