
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { WorkReportRecordsMfrmControllerService as WorkReportRecordsMfrmControllerService1 } from '../../../services/workreportrecords_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'listpageviewmodelmyLoadData1'
})
export class ListpageviewmodelmyLoadData1Handler extends CommandHandler {
    constructor(
        public _WorkReportRecordsMfrmControllerService1: WorkReportRecordsMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myLoadData', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._WorkReportRecordsMfrmControllerService1, 'myLoadData', args, context);
        });

    }
}