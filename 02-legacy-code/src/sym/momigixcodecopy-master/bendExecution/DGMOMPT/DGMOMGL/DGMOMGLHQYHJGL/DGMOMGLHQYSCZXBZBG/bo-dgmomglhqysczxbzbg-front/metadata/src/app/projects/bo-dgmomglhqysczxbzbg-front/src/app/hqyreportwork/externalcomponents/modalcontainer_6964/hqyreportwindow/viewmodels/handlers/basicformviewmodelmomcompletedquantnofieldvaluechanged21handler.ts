
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { HqyReportWindowFrmControllerService as HqyReportWindowFrmControllerService1 } from '../../services/hqyreportwindow_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodelmomCompletedQuantNoFieldValueChanged21'
})
export class Modalcontainer6964hqyreportwindowbasicformviewmodelmomCompletedQuantNoFieldValueChanged21Handler extends CommandHandler {
    constructor(
        public _HqyReportWindowFrmControllerService1: HqyReportWindowFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momCompletedQuantNoFieldValueChanged2', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}'
                    ];
            return this.invoke(this._HqyReportWindowFrmControllerService1, 'momCompletedQuantNoFieldValueChanged2', args, context);
        });

    }
}