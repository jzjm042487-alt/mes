
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ReportDevicewinFrmControllerService as ReportDevicewinFrmControllerService1 } from '../../services/reportdevicewin_frm_controller';
import { CardDataService as CardDataService1 } from '@farris/command-services';
import { StateMachineService as StateMachineService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodelbuttonClick1'
})
export class Modalcontainer7658reportdevicewinbasicformviewmodelbuttonClick1Handler extends CommandHandler {
    constructor(
        public _ReportDevicewinFrmControllerService1: ReportDevicewinFrmControllerService1,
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

        this.addTask('buttonClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._ReportDevicewinFrmControllerService1, 'buttonClick', args, context);
        });

        this.addTask('transit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/action}'
                    ];
            return this.invoke(this._StateMachineService1, 'transit', args, context);
        });

        this.addLink('add', 'buttonClick', `1==1`);
        this.addLink('buttonClick', 'transit', `1==1`);
    }
}