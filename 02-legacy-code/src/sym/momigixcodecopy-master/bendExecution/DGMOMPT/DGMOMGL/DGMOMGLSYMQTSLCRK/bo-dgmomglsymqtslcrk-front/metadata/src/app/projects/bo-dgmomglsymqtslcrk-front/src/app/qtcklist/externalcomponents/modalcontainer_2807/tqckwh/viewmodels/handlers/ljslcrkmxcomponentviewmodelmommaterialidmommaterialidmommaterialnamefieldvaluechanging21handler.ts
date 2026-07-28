
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { TQCKWHFrmControllerService as TQCKWHFrmControllerService1 } from '../../services/tqckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'ljslcrkmxcomponentviewmodelmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging21'
})
export class Modalcontainer2807tqckwhljslcrkmxcomponentviewmodelmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging21Handler extends CommandHandler {
    constructor(
        public _TQCKWHFrmControllerService1: TQCKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging2', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ckId}'
                    ];
            return this.invoke(this._TQCKWHFrmControllerService1, 'momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging2', args, context);
        });

    }
}