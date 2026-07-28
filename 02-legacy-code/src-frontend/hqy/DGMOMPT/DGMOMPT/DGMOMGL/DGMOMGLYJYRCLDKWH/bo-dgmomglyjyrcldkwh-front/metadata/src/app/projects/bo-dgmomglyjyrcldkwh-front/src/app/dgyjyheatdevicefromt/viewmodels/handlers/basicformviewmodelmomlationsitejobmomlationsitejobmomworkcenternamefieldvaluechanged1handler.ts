
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DgYjyheatDeviceFromTFrmControllerService as DgYjyheatDeviceFromTFrmControllerService1 } from '../../services/dgyjyheatdevicefromt_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1'
})
export class basicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1Handler extends CommandHandler {
    constructor(
        public _DgYjyheatDeviceFromTFrmControllerService1: DgYjyheatDeviceFromTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DgYjyheatDeviceFromTFrmControllerService1, 'momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged', args, context);
        });

    }
}