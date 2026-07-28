
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMBZGLGLYHFormFrmControllerService as DGMOMGLSYMBZGLGLYHFormFrmControllerService1 } from '../../services/dgmomglsymbzglglyhform_frm_controller';
import { CardDataService as CardDataService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'multiselectcomponentviewmodeladdActEmployee1'
})
export class Modalcontainer5343dgmomglsymbzglglyhformmultiselectcomponentviewmodeladdActEmployee1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMBZGLGLYHFormFrmControllerService1: DGMOMGLSYMBZGLGLYHFormFrmControllerService1,
        public _CardDataService1: CardDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('addActEmployee', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLSYMBZGLGLYHFormFrmControllerService1, 'addActEmployee', args, context);
        });

        this.addTask('save', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/successMsg}'
                    ];
            return this.invoke(this._CardDataService1, 'save', args, context);
        });

        this.addLink('addActEmployee', 'save', `1==1`);
    }
}