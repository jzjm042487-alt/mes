
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { HqyReportWorkFrmControllerService as HqyReportWorkFrmControllerService1 } from '../../services/hqyreportwork_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class toolBarItemClickHandler extends CommandHandler {
    constructor(
        public _HqyReportWorkFrmControllerService1: HqyReportWorkFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._HqyReportWorkFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}