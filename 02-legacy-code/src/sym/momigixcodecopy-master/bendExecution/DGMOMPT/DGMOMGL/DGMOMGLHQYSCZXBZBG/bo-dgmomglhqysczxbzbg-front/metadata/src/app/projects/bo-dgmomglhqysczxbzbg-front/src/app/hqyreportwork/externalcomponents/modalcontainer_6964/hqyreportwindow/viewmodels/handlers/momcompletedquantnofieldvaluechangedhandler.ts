
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { HqyReportWindowFrmControllerService as HqyReportWindowFrmControllerService1 } from '../../services/hqyreportwindow_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momCompletedQuantNoFieldValueChanged'
})
export class Modalcontainer6964hqyreportwindowmomCompletedQuantNoFieldValueChangedHandler extends CommandHandler {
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