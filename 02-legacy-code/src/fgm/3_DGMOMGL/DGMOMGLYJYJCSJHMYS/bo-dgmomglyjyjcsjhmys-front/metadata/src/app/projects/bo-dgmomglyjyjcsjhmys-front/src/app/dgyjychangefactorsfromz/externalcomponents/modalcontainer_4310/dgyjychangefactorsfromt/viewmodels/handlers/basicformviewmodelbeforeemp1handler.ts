
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DgYjyChangeFactorsFromTFrmControllerService as DgYjyChangeFactorsFromTFrmControllerService1 } from '../../services/dgyjychangefactorsfromt_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodelbeforeEmp1'
})
export class Modalcontainer4310dgyjychangefactorsfromtbasicformviewmodelbeforeEmp1Handler extends CommandHandler {
    constructor(
        public _DgYjyChangeFactorsFromTFrmControllerService1: DgYjyChangeFactorsFromTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('beforeEmp', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DgYjyChangeFactorsFromTFrmControllerService1, 'beforeEmp', args, context);
        });

    }
}