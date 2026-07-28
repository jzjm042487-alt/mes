
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { HqyReportWindowFrmControllerService as HqyReportWindowFrmControllerService1 } from '../../services/hqyreportwindow_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'dgmomhqybzbgdmxcomponentviewmodelmomCompletedQuantNoFieldValueChanged1'
})
export class Modalcontainer6964hqyreportwindowdgmomhqybzbgdmxcomponentviewmodelmomCompletedQuantNoFieldValueChanged1Handler extends CommandHandler {
    constructor(
        public _HqyReportWindowFrmControllerService1: HqyReportWindowFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momCompletedQuantNoFieldValueChanged', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._HqyReportWindowFrmControllerService1, 'momCompletedQuantNoFieldValueChanged', args, context);
        });

    }
}