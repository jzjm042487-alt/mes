
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { SelectReportUserFrmControllerService as SelectReportUserFrmControllerService1 } from '../../services/selectreportuser_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'multiselectcomponentviewmodeltoolBarItemClick21'
})
export class Modalcontainer1383selectreportusermultiselectcomponentviewmodeltoolBarItemClick21Handler extends CommandHandler {
    constructor(
        public _SelectReportUserFrmControllerService1: SelectReportUserFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._SelectReportUserFrmControllerService1, 'toolBarItemClick2', args, context);
        });

    }
}