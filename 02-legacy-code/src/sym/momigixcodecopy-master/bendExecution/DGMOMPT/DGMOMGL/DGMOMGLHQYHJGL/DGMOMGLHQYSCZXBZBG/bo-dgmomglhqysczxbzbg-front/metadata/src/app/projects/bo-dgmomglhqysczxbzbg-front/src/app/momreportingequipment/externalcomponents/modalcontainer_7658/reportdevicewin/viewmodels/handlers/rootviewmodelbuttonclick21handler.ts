
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ReportDevicewinFrmControllerService as ReportDevicewinFrmControllerService1 } from '../../services/reportdevicewin_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelbuttonClick21'
})
export class Modalcontainer7658reportdevicewinrootviewmodelbuttonClick21Handler extends CommandHandler {
    constructor(
        public _ReportDevicewinFrmControllerService1: ReportDevicewinFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('buttonClick2', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/momCompletedQuantNo}', 
                '{COMMAND~/params/reportingEquipment}', 
                '{COMMAND~/params/dispatchOrderId_qty}', 
                '{COMMAND~/params/finishedNum}'
                    ];
            return this.invoke(this._ReportDevicewinFrmControllerService1, 'buttonClick2', args, context);
        });

    }
}