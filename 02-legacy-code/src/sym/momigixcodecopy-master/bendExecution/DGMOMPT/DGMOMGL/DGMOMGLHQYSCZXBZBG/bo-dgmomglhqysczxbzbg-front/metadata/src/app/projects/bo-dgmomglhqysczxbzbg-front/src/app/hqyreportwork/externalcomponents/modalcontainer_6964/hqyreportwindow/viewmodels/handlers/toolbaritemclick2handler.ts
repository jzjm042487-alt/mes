
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { HqyReportWindowFrmControllerService as HqyReportWindowFrmControllerService1 } from '../../services/hqyreportwindow_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick2'
})
export class Modalcontainer6964hqyreportwindowtoolBarItemClick2Handler extends CommandHandler {
    constructor(
        public _HqyReportWindowFrmControllerService1: HqyReportWindowFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick2', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/save}', 
                '{COMMAND~/params/uuid}'
                    ];
            return this.invoke(this._HqyReportWindowFrmControllerService1, 'toolBarItemClick2', args, context);
        });

    }
}