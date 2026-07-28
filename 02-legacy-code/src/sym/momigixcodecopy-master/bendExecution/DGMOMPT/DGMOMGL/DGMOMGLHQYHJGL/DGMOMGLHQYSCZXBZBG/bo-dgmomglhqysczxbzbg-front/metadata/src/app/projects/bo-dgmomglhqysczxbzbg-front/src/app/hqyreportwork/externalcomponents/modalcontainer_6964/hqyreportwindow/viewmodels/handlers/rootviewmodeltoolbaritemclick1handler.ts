
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { HqyReportWindowFrmControllerService as HqyReportWindowFrmControllerService1 } from '../../services/hqyreportwindow_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick1'
})
export class Modalcontainer6964hqyreportwindowrootviewmodeltoolBarItemClick1Handler extends CommandHandler {
    constructor(
        public _HqyReportWindowFrmControllerService1: HqyReportWindowFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._HqyReportWindowFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}