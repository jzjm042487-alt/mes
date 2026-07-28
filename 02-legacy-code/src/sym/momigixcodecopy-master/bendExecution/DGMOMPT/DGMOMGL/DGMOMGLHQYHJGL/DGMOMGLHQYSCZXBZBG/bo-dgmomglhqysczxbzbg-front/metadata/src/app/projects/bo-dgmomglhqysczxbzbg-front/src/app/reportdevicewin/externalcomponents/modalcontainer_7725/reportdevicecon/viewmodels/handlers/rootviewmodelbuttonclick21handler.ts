
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ReportDeviceConFrmControllerService as ReportDeviceConFrmControllerService1 } from '../../services/reportdevicecon_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelbuttonClick21'
})
export class Modalcontainer7725reportdeviceconrootviewmodelbuttonClick21Handler extends CommandHandler {
    constructor(
        public _ReportDeviceConFrmControllerService1: ReportDeviceConFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('buttonClick2', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/uuid}', 
                '{COMMAND~/params/MomBinBarCode}', 
                '{COMMAND~/params/MomCompletedQuantNo}'
                    ];
            return this.invoke(this._ReportDeviceConFrmControllerService1, 'buttonClick2', args, context);
        });

    }
}