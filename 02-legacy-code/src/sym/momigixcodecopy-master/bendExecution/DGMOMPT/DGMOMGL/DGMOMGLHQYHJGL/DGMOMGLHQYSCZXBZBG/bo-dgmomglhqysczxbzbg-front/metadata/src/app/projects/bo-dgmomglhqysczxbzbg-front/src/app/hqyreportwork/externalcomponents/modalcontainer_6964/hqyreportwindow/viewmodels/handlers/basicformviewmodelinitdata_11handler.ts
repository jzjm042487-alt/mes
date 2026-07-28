
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { HqyReportWindowFrmControllerService as HqyReportWindowFrmControllerService1 } from '../../services/hqyreportwindow_frm_controller';
import { CardDataService as CardDataService1 } from '@farris/command-services';
import { StateMachineService as StateMachineService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodelinitData_11'
})
export class Modalcontainer6964hqyreportwindowbasicformviewmodelinitData_11Handler extends CommandHandler {
    constructor(
        public _HqyReportWindowFrmControllerService1: HqyReportWindowFrmControllerService1,
        public _CardDataService1: CardDataService1,
        public _StateMachineService1: StateMachineService1
    ) {
        super();
    }

    schedule() {
        this.addTask('add', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._CardDataService1, 'add', args, context);
        });

        this.addTask('initData', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._HqyReportWindowFrmControllerService1, 'initData', args, context);
        });

        this.addTask('transit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/action}'
                    ];
            return this.invoke(this._StateMachineService1, 'transit', args, context);
        });

        this.addLink('add', 'initData', `1==1`);
        this.addLink('initData', 'transit', `1==1`);
    }
}