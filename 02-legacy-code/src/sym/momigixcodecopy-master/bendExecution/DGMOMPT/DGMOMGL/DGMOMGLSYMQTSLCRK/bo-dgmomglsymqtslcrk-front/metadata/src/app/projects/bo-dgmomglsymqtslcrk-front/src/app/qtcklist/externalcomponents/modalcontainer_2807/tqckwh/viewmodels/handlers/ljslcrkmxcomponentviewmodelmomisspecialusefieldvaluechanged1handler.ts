
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { TQCKWHFrmControllerService as TQCKWHFrmControllerService1 } from '../../services/tqckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'ljslcrkmxcomponentviewmodelmomIsSpecialUseFieldValueChanged1'
})
export class Modalcontainer2807tqckwhljslcrkmxcomponentviewmodelmomIsSpecialUseFieldValueChanged1Handler extends CommandHandler {
    constructor(
        public _TQCKWHFrmControllerService1: TQCKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momIsSpecialUseFieldValueChanged', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/sfzy}'
                    ];
            return this.invoke(this._TQCKWHFrmControllerService1, 'momIsSpecialUseFieldValueChanged', args, context);
        });

    }
}